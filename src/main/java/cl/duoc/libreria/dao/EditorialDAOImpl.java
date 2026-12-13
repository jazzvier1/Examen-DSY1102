package cl.duoc.libreria.dao;
import cl.duoc.libreria.model.Editorial;
import cl.duoc.libreria.utils.Conexion;

import java.util.ArrayList;
import java.sql.*;

public class EditorialDAOImpl implements EditorialDAO {

    @Override
    public int insertar(Editorial editorial) {
        String sql = "INSERT INTO editorial (nombre, pais, telefono) VALUES (?, ?, ?)";

        try {
            Connection cone = new Conexion().getCone();
            PreparedStatement ps = cone.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, editorial.getNombre());
            ps.setString(2, editorial.getPais());
            ps.setInt(3, editorial.getTelefono());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            int idGenerado = 0;
            if (rs.next()) {
                idGenerado = rs.getInt(1);
            }

            cone.close();
            return idGenerado;
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar la editorial: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<Editorial> listarTodos() {
        String sql = "SELECT * FROM editorial";
        ArrayList<Editorial> lista = new ArrayList<>();

        try {
            Connection cone = new Conexion().getCone();
            PreparedStatement ps = cone.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Editorial editorial = new Editorial (
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("pais"),
                        rs.getInt("telefono")
                );
                lista.add(editorial);
        }
            cone.close();

        }catch (SQLException ex) {
            throw new RuntimeException("Error al mostrar editoriales: " + ex.getMessage());
        }
        return lista;
    }
}
