package cl.duoc.libreria.dao;

import cl.duoc.libreria.model.Editorial;
import cl.duoc.libreria.utils.Conexion;

import java.sql.*;
import java.util.ArrayList;

public class EditorialDAOImpl implements EditorialDAO {

    @Override
    public int insertar(Editorial editorial) throws SQLException {
        int idGenerado = 0;
        Connection cone = new Conexion().getCone();
        if (cone == null) {
            throw new SQLException("No se pudo conectar a la base de datos.");
        }
        try {
            String sql = "INSERT INTO editorial (nombre, pais, telefono) VALUES (?, ?, ?)";
            PreparedStatement ps = cone.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, editorial.getNombre());
            ps.setString(2, editorial.getPais());
            ps.setInt(3, editorial.getTelefono());

            int filas = ps.executeUpdate();
            if (filas == 1) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    idGenerado = rs.getInt(1);
                }
            }
        } finally {
            cone.close();
        }
        return idGenerado;
    }

    @Override
    public ArrayList<Editorial> listarTodos() throws SQLException {
        ArrayList<Editorial> editoriales = new ArrayList<>();
        Connection cone = new Conexion().getCone();
        if (cone == null) {
            throw new SQLException("No se pudo conectar a la base de datos.");
        }
        try {
            String sql = "SELECT * FROM editorial";
            PreparedStatement ps = cone.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Editorial editorial = new Editorial(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("pais"),
                        rs.getInt("telefono")
                );
                editoriales.add(editorial);
            }
        } finally {
            cone.close();
        }
        return editoriales;
    }
}