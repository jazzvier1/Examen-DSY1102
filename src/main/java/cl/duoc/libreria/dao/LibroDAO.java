package cl.duoc.libreria.dao;

import cl.duoc.libreria.model.Libro;

import java.sql.SQLException;
import java.util.ArrayList;

public interface LibroDAO {
    boolean agregarLibro(Libro libro) throws SQLException;
    boolean modificarLibro(Libro libro) throws SQLException;
    boolean eliminarLibro(String codigo) throws SQLException;
    ArrayList<Libro> obtenerLibros() throws SQLException;
}
