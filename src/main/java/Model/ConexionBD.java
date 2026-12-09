package Model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private final String USER = "root";
    private final String PWD = "root";
    private final String URL = "jdbc:mysql://localhost:3306/pizzeria";

    public Connection abrirConexion() {
        try {
            return DriverManager.getConnection(URL, USER, PWD);
        } catch (SQLException e) {
            e.printStackTrace(); // Muestra la causa real en la consola
            return null;
        }

    }
}
