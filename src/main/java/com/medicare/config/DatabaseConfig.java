package com.medicare.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    // Configuración de la base de datos
    private static final String DB_URL = "jdbc:mysql://localhost:3306/medicare";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";

    // Constructor privado para evitar instanciación
    private DatabaseConfig() {
    }

    /**
     * Método para obtener una conexión a la base de datos.
     * 
     * @return Connection objeto de conexión a la base de datos.
     * @throws SQLException si ocurre un error al conectarse.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Registrar el driver de MySQL si es necesario (opcional para versiones modernas)
            // Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
            throw e;
        }
    }
}

