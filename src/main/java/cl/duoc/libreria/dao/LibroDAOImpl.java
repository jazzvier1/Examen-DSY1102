package cl.duoc.libreria.dao;

import cl.duoc.libreria.model.*;
import cl.duoc.libreria.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class LibroDAOImpl implements LibroDAO {

    @Override
    public boolean agregarLibro(Libro libro) throws SQLException {
        boolean resp = false;
        Connection cone = new Conexion().getCone();
        if (cone == null) {
            throw new SQLException("No se pudo conectar a la base de datos.");
        }
        try {
            String sql = "INSERT INTO libro (codigo, titulo, autor, fecha_lanzamiento, precio_base, estado, tipo, paginas, tapa_dura, edad_recomendada, interactivo, id_editorial) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = cone.prepareStatement(sql);

            ps.setString(1, libro.getCodigo());
            ps.setString(2, libro.getTitulo());
            ps.setString(3, libro.getAutor());
            ps.setDate(4, Date.valueOf(libro.getFechaLanzamiento()));
            ps.setInt(5, libro.getPrecioBase());
            ps.setString(6, libro.getEstado().name());
            ps.setString(7, libro.getTipo());
            if (libro instanceof Novela novela) {
                ps.setInt(8, novela.getPaginas());
                ps.setBoolean(9, novela.isTapaDura());
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.BOOLEAN);
            } else if (libro instanceof Infantil infantil) {
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.BOOLEAN);
                ps.setInt(10, infantil.getEdadRecomendada());
                ps.setBoolean(11, infantil.isInteractivo());
            }
            ps.setInt(12, libro.getEditorial().getId());

            int filas = ps.executeUpdate();
            if (filas == 1) {
                resp = true;
            }
        } finally {
            cone.close();
        }
        return resp;
    }

    @Override
    public boolean modificarLibro(Libro libro) throws SQLException {
        boolean resp = false;
        Connection cone = new Conexion().getCone();
        if (cone == null) {
            throw new SQLException("No se pudo conectar a la base de datos.");
        }
        try {
            String sql = "UPDATE libro SET titulo=?, autor=?, fecha_lanzamiento=?, precio_base=?, estado=?, tipo=?, paginas=?, tapa_dura=?, edad_recomendada=?, interactivo=?, id_editorial=? WHERE codigo=?";
            PreparedStatement ps = cone.prepareStatement(sql);

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setDate(3, Date.valueOf(libro.getFechaLanzamiento()));
            ps.setInt(4, libro.getPrecioBase());
            ps.setString(5, libro.getEstado().name());
            ps.setString(6, libro.getTipo());
            if (libro instanceof Novela novela) {
                ps.setInt(7, novela.getPaginas());
                ps.setBoolean(8, novela.isTapaDura());
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.BOOLEAN);
            } else if (libro instanceof Infantil infantil) {
                ps.setNull(7, Types.INTEGER);
                ps.setNull(8, Types.BOOLEAN);
                ps.setInt(9, infantil.getEdadRecomendada());
                ps.setBoolean(10, infantil.isInteractivo());
            }
            ps.setInt(11, libro.getEditorial().getId());
            ps.setString(12, libro.getCodigo());

            int filas = ps.executeUpdate();
            if (filas == 1) {
                resp = true;
            }
        } finally {
            cone.close();
        }
        return resp;
    }

    @Override
    public boolean eliminarLibro(String codigo) throws SQLException {
        boolean resp = false;
        Connection cone = new Conexion().getCone();
        if (cone == null) {
            throw new SQLException("No se pudo conectar a la base de datos.");
        }
        try {
            String sql = "DELETE FROM libro WHERE codigo=?";
            PreparedStatement ps = cone.prepareStatement(sql);
            ps.setString(1, codigo);

            int filas = ps.executeUpdate();
            if (filas == 1) {
                resp = true;
            }
        } finally {
            cone.close();
        }
        return resp;
    }

    @Override
    public ArrayList<Libro> obtenerLibros() throws SQLException {
        ArrayList<Libro> libros = new ArrayList<>();
        Connection cone = new Conexion().getCone();
        if (cone == null) {
            throw new SQLException("No se pudo conectar a la base de datos.");
        }
        try {
            String sql = "SELECT * FROM libro JOIN editorial ON libro.id_editorial = editorial.id";
            PreparedStatement ps = cone.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Editorial editorial = new Editorial(
                        rs.getInt("id_editorial"),
                        rs.getString("nombre"),
                        rs.getString("pais"),
                        rs.getInt("telefono")
                );

                String codigo = rs.getString("codigo");
                String titulo = rs.getString("titulo");
                String autor = rs.getString("autor");
                LocalDate fecha = rs.getDate("fecha_lanzamiento").toLocalDate();
                int precioBase = rs.getInt("precio_base");
                EstadoLibro estado = EstadoLibro.valueOf(rs.getString("estado"));
                String tipo = rs.getString("tipo");

                Libro libro;
                if (tipo.equals("Novela")) {
                    libro = new Novela(codigo, titulo, autor,
                            rs.getInt("paginas"), rs.getBoolean("tapa_dura"),
                            fecha, precioBase, estado, editorial);
                } else {
                    libro = new Infantil(codigo, titulo, autor,
                            rs.getInt("edad_recomendada"), rs.getBoolean("interactivo"),
                            fecha, precioBase, estado, editorial);
                }
                libros.add(libro);
            }
        } finally {
            cone.close();
        }
        return libros;
    }
}