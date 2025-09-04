package com.medicare.model.dao;

import com.medicare.model.Paciente;
import com.medicare.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    // Método para insertar un nuevo paciente
    public boolean crearPaciente(Paciente paciente) {
        String sql = "INSERT INTO paciente (nombre, dni, fechaNacimiento, telefono) VALUES (?, ?, ?, ?)";
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, paciente.getNombre());
            statement.setString(2, paciente.getDni());
            statement.setDate(3, paciente.getFechaNacimiento());
            statement.setString(4, paciente.getTelefono());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al crear paciente: " + e.getMessage());
            return false;
        }
    }

    // Método para obtener todos los pacientes
    public List<Paciente> obtenerTodosLosPacientes() {
        List<Paciente> pacientes = new ArrayList<>();
        String sql = "SELECT * FROM paciente";

        try (Connection connection = DatabaseConfig.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Paciente paciente = new Paciente (
                        resultSet.getInt("idPaciente"),
                        resultSet.getString("nombre"),
                        resultSet.getString("dni"),
                        resultSet.getDate("fechaNacimiento"),
                        resultSet.getString("telefono")
                );
                pacientes.add(paciente);
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener pacientes: " + e.getMessage());
        }
        return pacientes;
    }
    
    // Obtener un paciente por búsqueda
    public List<Paciente> obtenerPaciente(String busqueda) {
        String sql = "SELECT * FROM paciente WHERE nombre LIKE ? OR nombre LIKE ?";
        List<Paciente> pacientes = new ArrayList<>();
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setString(1, busqueda + "%");
            statement.setString(2, "% " + busqueda + "%");

            ResultSet resultSet = statement.executeQuery();
            
            while (resultSet.next()) {
                Paciente paciente = new Paciente(
                    resultSet.getInt("idPaciente"),
                    resultSet.getString("nombre"),
                    resultSet.getString("dni"),
                    resultSet.getDate("fechaNacimiento"),
                    resultSet.getString("telefono")
                );
                pacientes.add(paciente);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pacientes;
    }

    // Método para obtener un paciente por su id
    public Paciente obtenerPacientePorId(int idPaciente) {
        String sql = "SELECT * FROM paciente WHERE idPaciente = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, idPaciente);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Paciente (
                        resultSet.getInt("idPaciente"),
                        resultSet.getString("nombre"),
                        resultSet.getString("dni"),
                        resultSet.getDate("fechaNacimiento"),
                        resultSet.getString("telefono")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener paciente por id: " + e.getMessage());
        }
        return null;
    }
    
    // Método para obtener un paciente por su DNI
    public Paciente obtenerPacientePorDni(String dni) {
        String sql = "SELECT * FROM paciente WHERE dni = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, dni);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Paciente (
                        resultSet.getInt("idPaciente"),
                        resultSet.getString("nombre"),
                        resultSet.getString("dni"),
                        resultSet.getDate("fechaNacimiento"),
                        resultSet.getString("telefono")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener paciente por DNI: " + e.getMessage());
        }
        return null;
    }

    // Método para actualizar la información de un paciente
    public boolean actualizarPaciente(Paciente paciente) {
        String sql = "UPDATE paciente SET nombre = ?, dni = ?, fechaNacimiento = ?, telefono = ? WHERE idPaciente = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, paciente.getNombre());
            statement.setString(2, paciente.getDni());
            statement.setDate(3, paciente.getFechaNacimiento());
            statement.setString(4, paciente.getTelefono());
            statement.setInt(5, paciente.getIdPaciente());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar paciente: " + e.getMessage());
            return false;
        }
    }

    // Método para eliminar un paciente
    public boolean eliminarPaciente(int idPaciente) {
        String sql = "DELETE FROM paciente WHERE idPaciente = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, idPaciente);

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar paciente: " + e.getMessage());
            return false;
        }
    }

    // Método para verificar si ya existe un paciente por su DNI
    public boolean verificarExistenciaPaciente(String dni) {
        String sql = "SELECT * FROM paciente WHERE dni = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, dni);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }

        } catch (SQLException e) {
            System.err.println("Error al verificar existencia de paciente: " + e.getMessage());
            return false;
        }
    }
}
