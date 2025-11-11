package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/login_app?useSSL=false&serverTimezone=America/Bogota";
    private static final String USER = "root";
    private static final String PASS = "root";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Driver MySQL no encontrado", e);
        } catch (SQLException e) {
            throw new RuntimeException("Error conectando a la base de datos", e);
        }
    }

    public static void probarConexion() {
        try (Connection con = getConnection()) {
            System.out.println("¡Conexión exitosa a MySQL!");
        } catch (Exception e) {
            System.err.println("Fallo la conexión: " + e.getMessage());
        }
    }
}
