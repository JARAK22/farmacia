package models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionMySQL {

    private String database_name = "pharmacy_database";
    private String user = "root";
    private String password = "J@ider200122";
    private String url = "jdbc:mysql://localhost:3306/" + database_name;
    Connection conn = null;

    public Connection getConnection() {
        try {
            // Obtener valor del driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Obtener la conexión
            conn = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException e) {
            System.err.println("Ha ocurrido un ClassNotFoundException " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Ha ocurrido un SQLExecption " + e.getMessage());
        }
        return conn;
    }
}
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//
//public class ConnectionMySQL {
//    public static void main(String[] args) {
//        // Configura los detalles de la conexión
//        String url = "jdbc:mysql://localhost:3306/pharmacy_database";
//        String user = "root";
//        String password = "J@ider200122";
//
//        try {
//            // Intenta cargar el controlador JDBC
//            Class.forName("com.mysql.cj.jdbc.Driver");
//
//            // Establece la conexión a la base de datos
//            Connection connection = DriverManager.getConnection(url, user, password);
//
//            // Crea una declaración SQL
//            Statement statement = connection.createStatement();
//
//            // Ejecuta una consulta simple
//            ResultSet resultSet = statement.executeQuery("SELECT 1");
//
//            // Comprueba si se obtuvo algún resultado
//            if (resultSet.next()) {
//                System.out.println("Conexión exitosa a la base de datos.");
//            } else {
//                System.out.println("No se pudo obtener resultados de la base de datos.");
//            }
//
//            // Cierra los recursos
//            resultSet.close();
//            statement.close();
//            connection.close();
//        } catch (ClassNotFoundException e) {
//            System.err.println("Error: No se pudo cargar el controlador JDBC.");
//            e.printStackTrace();
//        } catch (SQLException e) {
//            System.err.println("Error: No se pudo conectar a la base de datos.");
//            e.printStackTrace();
//        }
//    }
//}

