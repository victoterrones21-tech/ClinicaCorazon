package com.clinica;

import com.clinica.util.Conexion;
import com.clinica.util.Estilos;
import com.clinica.view.MainFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Estilos.aplicarLookAndFeel();
            String error = Conexion.probar();
            if (error != null) {
                JOptionPane.showMessageDialog(null,
                        error + "\n\nConfigura la conexion en src/main/resources/config.properties",
                        "No se pudo conectar a SQL Server", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
            new MainFrame().setVisible(true);
        });
    }
}
