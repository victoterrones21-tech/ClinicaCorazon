package com.clinica.util;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class Conexion {
    private static final String ARCHIVO = "config.properties";
    private static Properties configuracion;

    private Conexion() {
    }

    public static Connection obtener() throws SQLException {
        Properties p = configuracion();
        SQLException ultimo = null;

        for (int intento = 1; intento <= 4; intento++) {
            try {
                return DriverManager.getConnection(
                        p.getProperty("url"),
                        p.getProperty("usuario"),
                        p.getProperty("clave"));
            } catch (SQLException e) {
                String msg = e.getMessage() == null ? "" : e.getMessage();
                if (!msg.contains("Connection reset") && !msg.contains("connection was closed")) {
                    throw e;
                }
                ultimo = e;
                try {
                    Thread.sleep(150L * intento);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw e;
                }
            }
        }
        throw ultimo;
    }

    public static String probar() {
        try (Connection con = obtener()) {
            return con.isValid(3) ? null : "La conexion no respondio.";
        } catch (SQLException e) {
            return traducirError(e);
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    public static final Object CANDADO = new Object();
    private static Connection compartida;
    private static boolean cierreRegistrado;

    public static Connection compartida() throws SQLException {
        if (compartida == null || compartida.isClosed() || !compartida.isValid(3)) {
            descartar();
            compartida = obtener();
            if (!cierreRegistrado) {
                Runtime.getRuntime().addShutdownHook(new Thread(Conexion::descartar));
                cierreRegistrado = true;
            }
        }
        return compartida;
    }

    public static void descartar() {
        if (compartida != null) {
            try {
                compartida.close();
            } catch (SQLException ignorado) {
            }
            compartida = null;
        }
    }

    public static boolean esCorte(SQLException e) {
        String msg = e.getMessage() == null ? "" : e.getMessage().toLowerCase();
        return msg.contains("connection reset") || msg.contains("connection was closed")
                || msg.contains("connection is closed") || msg.contains("socket closed")
                || msg.contains("broken pipe") || msg.contains("conexión se cerró");
    }

    public static String traducirError(SQLException e) {
        String msg = e.getMessage() == null ? "" : e.getMessage();
        if (esCorte(e)) {
            return "Se perdió la conexión con SQL Server.\n"
                    + "Vuelve a intentarlo. Si se repite, revisa que el servicio SQL Server esté iniciado.";
        }
        if (msg.contains("Login failed") || msg.contains("Error de inicio de sesi")) {
            return "Usuario o clave de SQL Server incorrectos.\nRevisa usuario y clave en config.properties.";
        }
        if (msg.contains("TCP/IP") || msg.contains("connect timed out") || msg.contains("Connection refused")) {
            return "No se pudo llegar a SQL Server.\n"
                    + "1) Verifica que el servicio SQL Server este iniciado.\n"
                    + "2) Activa TCP/IP en SQL Server Configuration Manager (puerto 1433).\n"
                    + "3) Revisa la url en config.properties.";
        }
        if (msg.contains("Cannot open database") || msg.contains("No se puede abrir la base de datos")) {
            return "La base de datos ClinicaCorazon no existe.\n"
                    + "Ejecuta primero ClinicaCorazon.sql y luego RegitrosClinica.sql.";
        }
        if (msg.contains("No suitable driver")) {
            return "No se encontro el driver de SQL Server.\n"
                    + "Haz clic derecho en el proyecto > Build para que Maven descargue mssql-jdbc.";
        }
        return "Error de base de datos: " + msg;
    }

    private static synchronized Properties configuracion() {
        if (configuracion != null) {
            return configuracion;
        }
        Properties p = new Properties();
        Path externo = Path.of(ARCHIVO);
        try {
            if (Files.exists(externo)) {
                try (InputStream in = Files.newInputStream(externo)) {
                    p.load(in);
                }
            } else {
                try (InputStream in = Conexion.class.getClassLoader().getResourceAsStream(ARCHIVO)) {
                    if (in == null) {
                        throw new IllegalStateException("No se encontro config.properties.");
                    }
                    p.load(in);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer config.properties: " + e.getMessage(), e);
        }
        if (p.getProperty("url") == null) {
            throw new IllegalStateException("Falta la propiedad 'url' en config.properties.");
        }
        configuracion = p;
        return p;
    }
}
