package cl.duoc.libreria.repository;

import cl.duoc.libreria.dao.EditorialDAO;
import cl.duoc.libreria.dao.LibroDAO;
import cl.duoc.libreria.model.Editorial;
import cl.duoc.libreria.model.Libro;

import java.sql.SQLException;
import java.util.ArrayList;

public class LibreriaRepository {
    private LibroDAO libroDAO;
    private EditorialDAO editorialDAO;
    private ArrayList<Libro> libros;
    private ArrayList<Editorial> editoriales;

    public LibreriaRepository(LibroDAO libroDAO, EditorialDAO editorialDAO) throws SQLException {
        this.libroDAO = libroDAO;
        this.editorialDAO = editorialDAO;
        this.libros = libroDAO.obtenerLibros();
        this.editoriales = editorialDAO.listarTodos();
    }

    public ArrayList<Libro> listarLibros() {
        return libros;
    }

    public void registrarLibro(Libro libro) throws SQLException {
        for (Libro l : libros) {
            if (l.getCodigo().equals(libro.getCodigo())) {
                throw new IllegalArgumentException("El código " + libro.getCodigo() + " ya está registrado.");
            }
        }
        if (libroDAO.agregarLibro(libro)) {
            libros.add(libro);
        } else {
            throw new SQLException("No se pudo registrar el libro.");
        }
    }

    public void editarLibro(Libro libro) throws SQLException {
        if (!libro.esModificable()) {
            throw new IllegalStateException("No se puede editar un libro vendido.");
        }
        if (!libroDAO.modificarLibro(libro)) {
            throw new SQLException("No se pudo modificar el libro.");
        }
    }

    public void eliminarLibro(Libro libro) throws SQLException {
        if (!libro.esModificable()) {
            throw new IllegalStateException("No se puede eliminar un libro vendido.");
        }
        if (libroDAO.eliminarLibro(libro.getCodigo())) {
            libros.remove(libro);
        } else {
            throw new SQLException("No se pudo eliminar el libro.");
        }
    }

    public void avanzarEstado(Libro libro) throws SQLException {
        libro.avanzarEstado();
        if (!libroDAO.modificarLibro(libro)) {
            throw new SQLException("No se pudo guardar el nuevo estado.");
        }
    }

    public ArrayList<Editorial> listarEditoriales() {
        return editoriales;
    }

    public void registrarEditorial(Editorial editorial) throws SQLException {
        int id = editorialDAO.insertar(editorial);
        if (id > 0) {
            editorial.setId(id);
            editoriales.add(editorial);
        } else {
            throw new SQLException("No se pudo registrar la editorial.");
        }
    }

    public void registrarEditorial(String nombre, String pais, int telefono) throws SQLException {
        registrarEditorial(new Editorial(nombre, pais, telefono));
    }
}