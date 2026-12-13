package cl.duoc.libreria.dao;

import cl.duoc.libreria.model.*;
import cl.duoc.libreria.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class LibroDAOImpl implements LibroDAO {

    @Override
    public void agregarLibro(Libro libro) {
        String sql = "INSERT INTO libro (codigo, titulo, autor, fecha_lanzamiento, precio_base, estado, tipo, paginas, tapa_dura, edad_recomendada, interactivo, id_editorial) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection cone = new Conexion().getCone();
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
            ps.executeUpdate();

            cone.close();
        } catch (SQLException ex) {
            throw new RuntimeException("Error al registrar el libro: " + ex.getMessage());
        }
    }

    @Override
    public void modificarLibro(Libro libro) {
        String sql = "UPDATE libro SET titulo=?,autor=?, fecha_lanzamiento=?, precio_base=?, estado=?, tipo=?, paginas=?, tapa_dura=?, edad_recomendada=?, interactivo=?, id_editorial=? WHERE codigo =? ";

        try {
            Connection cone = new Conexion().getCone();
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

            ps.executeUpdate();

            cone.close();
        } catch (SQLException ex) {
            throw new RuntimeException("Error al modificar el libro: " + ex.getMessage());
        }
    }

    @Override
    public void eliminarLibro(String codigo) {
        String sql = "DELETE FROM libro WHERE codigo =? ";

        try {
            Connection cone = new Conexion().getCone();
            PreparedStatement ps = cone.prepareStatement(sql);

            ps.setString(1, codigo);

            ps.executeUpdate();

            cone.close();
        } catch (SQLException ex) {
            throw new RuntimeException("Error al eliminar el libro: " + ex.getMessage());
        }
    }

    private Libro crearLibro(ResultSet rs) throws SQLException {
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
       String tipo =  rs.getString("tipo");

       if (tipo.equals("Novela")) {
           return new Novela(
                   codigo,
                   titulo,
                   autor,
                   rs.getInt("paginas"),
                   rs.getBoolean("tapa_dura"),
                   fecha,
                   precioBase,
                   estado,
                   editorial
           );
       } else {
           return new Infantil(
                   codigo,
                   titulo,
                   autor,
                   rs.getInt("edad_recomendada"),
                   rs.getBoolean("interactivo"),
                   fecha,
                   precioBase,
                   estado,
                   editorial
           );
       }
    }

    @Override
    public ArrayList<Libro> obtenerLibros() {
        String sql = "SELECT * FROM libro libro JOIN editorial editorial ON libro.id_editorial = editorial.id";
        ArrayList<Libro> lista = new ArrayList<>();

        try {
            Connection cone = new Conexion().getCone();
            PreparedStatement ps = cone.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(crearLibro(rs));
            }

            cone.close();
        }catch (SQLException ex){
            throw new RuntimeException("Error al obtener los libros "+ ex.getMessage());
        }
        return lista;
    }

    @Override
    public Libro obtenerLibro(String codigo) {
        String sql = "SELECT * FROM libro libro JOIN editorial editorial ON libro.id_editorial = editorial.id WHERE libro.codigo=?";
        Libro libro = null;

        try {
            Connection cone = new Conexion().getCone();
            PreparedStatement ps = cone.prepareStatement(sql);
            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                libro = crearLibro(rs);
            }

            cone.close();
        }catch (SQLException ex){
            throw new RuntimeException("Error al buscar el libro: "+ ex.getMessage());
        }
        return libro;
    }
}
