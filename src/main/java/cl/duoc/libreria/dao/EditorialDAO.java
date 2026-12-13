package cl.duoc.libreria.dao;

import cl.duoc.libreria.model.Editorial;
import java.util.ArrayList;

public interface EditorialDAO {

    int insertar(Editorial editorial);

    ArrayList<Editorial> listarTodos();
}
