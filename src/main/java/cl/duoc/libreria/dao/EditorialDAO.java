package cl.duoc.libreria.dao;

import cl.duoc.libreria.model.Editorial;

import java.sql.SQLException;
import java.util.ArrayList;

public interface EditorialDAO {
    int insertar(Editorial editorial) throws SQLException;
    ArrayList<Editorial> listarTodos() throws SQLException;
}