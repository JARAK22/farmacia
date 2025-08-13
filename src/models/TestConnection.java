package models;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {
        ConnectionMySQL connectionManager = new ConnectionMySQL();
        Connection conn = connectionManager.getConnection();

        if (conn != null) {
            System.out.println("¡Conexión exitosa!");
            // Puedes realizar consultas o acciones adicionales aquí
            // Por ejemplo: Consultar datos de la base de datos
        } else {
            System.err.println("Error al conectar a la base de datos.");
        }
    }
}
