package cl.duoc.libreria.dao;

import cl.duoc.libreria.model.Libro;

import java.util.ArrayList;

public interface LibroDAO {
    void agregarLibro(Libro libro);
    void modificarLibro(Libro libro);
    void eliminarLibro(String codigo);
    ArrayList<Libro> obtenerLibros();
    Libro obtenerLibro(String codigo);

}
