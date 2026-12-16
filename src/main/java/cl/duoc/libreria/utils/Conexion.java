package cl.duoc.libreria.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    private static final String url = "jdbc:mysql://localhost:3306/libreria";
    private static final String user ="root";
    private static final String pass = "";
    private Connection cone;

    public Conexion() {
        try {
            cone = DriverManager.getConnection(url,user,pass);
        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }
    }

    public Connection getCone() {
        return cone;
    }
}
