package com.clinica.dao;

import com.clinica.model.Pago;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class PagoDAO extends DAOBase<Pago> {
    @Override
    protected String consultaBase() {
        return "SELECT pg.IdPago, pg.IdCita, pg.FechaPago, pg.Monto, pg.MetodoPago, pg.Estado "
                + "FROM Pago pg INNER JOIN Cita c ON c.IdCita = pg.IdCita";
    }

    @Override
    protected String columnaId() {
        return "pg.IdPago";
    }

    @Override
    protected Pago mapear(ResultSet rs) throws SQLException {
        return new Pago(rs.getInt("IdPago"), rs.getInt("IdCita"), SQL.fecha(rs, "FechaPago"),
                rs.getBigDecimal("Monto"), SQL.texto(rs, "MetodoPago"), SQL.texto(rs, "Estado"));
    }

    @Override
    public List<Pago> listar() {
        return consultarLista(consultaBase() + " ORDER BY pg.FechaPago DESC, pg.IdPago DESC");
    }

    public Optional<Pago> ultimoDelPaciente(int idPaciente) {
        return consultarUno("SELECT TOP 1 * FROM (" + consultaBase() + " WHERE c.IdPaciente = ?) x "
                + "ORDER BY x.FechaPago DESC, x.IdPago DESC", idPaciente);
    }

    @Override
    public Pago insertar(Pago p) {
        int id = SQL.conConexion(con -> SQL.insertar(con,
                "INSERT INTO Pago (IdCita, FechaPago, Monto, MetodoPago, Estado) VALUES (?, ?, ?, ?, ?)",
                p.getIdCita(), p.getFechaPago(), p.getMonto(), p.getMetodoPago(), p.getEstado()));
        p.setId(id);
        return p;
    }

    @Override
    public boolean actualizar(Pago p) {
        return SQL.ejecutar("UPDATE Pago SET FechaPago = ?, Monto = ?, MetodoPago = ?, Estado = ? WHERE IdPago = ?",
                p.getFechaPago(), p.getMonto(), p.getMetodoPago(), p.getEstado(), p.getId()) > 0;
    }

    @Override
    public boolean eliminar(Integer id) {
        return SQL.ejecutar("DELETE FROM Pago WHERE IdPago = ?", id) > 0;
    }
}
