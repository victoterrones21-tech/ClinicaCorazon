package com.clinica.dao;

import com.clinica.model.Especialidad;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class EspecialidadDAO extends DAOBase<Especialidad> {
    @Override
    protected String consultaBase() {
        return "SELECT IdEspecialidad, Nombre, Descripcion FROM Especialidad";
    }

    @Override
    protected String columnaId() {
        return "IdEspecialidad";
    }

    @Override
    protected Especialidad mapear(ResultSet rs) throws SQLException {
        return new Especialidad(rs.getInt("IdEspecialidad"), SQL.texto(rs, "Nombre"), SQL.texto(rs, "Descripcion"));
    }

    @Override
    public List<Especialidad> listar() {
        return consultarLista(consultaBase() + " ORDER BY Nombre");
    }

    @Override
    public Especialidad insertar(Especialidad e) {
        int id = SQL.conConexion(con -> SQL.insertar(con,
                "INSERT INTO Especialidad (Nombre, Descripcion) VALUES (?, ?)", e.getNombre(), e.getDescripcion()));
        e.setId(id);
        return e;
    }

    @Override
    public boolean actualizar(Especialidad e) {
        return SQL.ejecutar("UPDATE Especialidad SET Nombre = ?, Descripcion = ? WHERE IdEspecialidad = ?",
                e.getNombre(), e.getDescripcion(), e.getId()) > 0;
    }

    @Override
    public boolean eliminar(Integer id) {
        if (contar("SELECT COUNT(*) FROM Medico WHERE IdEspecialidad = ?", id) > 0) {
            throw new DatosException("No se puede eliminar: hay medicos con esta especialidad.");
        }
        return SQL.ejecutar("DELETE FROM Especialidad WHERE IdEspecialidad = ?", id) > 0;
    }
}
