package com.medicare.model.dao;

import com.medicare.model.Cita;
import com.medicare.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {

    // Método para insertar una nueva cita
    public boolean insertarCita(Cita cita) {
        String query = "INSERT INTO cita (fecha, hora, idPaciente, idMedico) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setDate(1, cita.getFecha());
            statement.setTime(2, cita.getHora());
            statement.setInt(3, cita.getIdPaciente());
            statement.setInt(4, cita.getIdMedico());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar la cita: " + e.getMessage());
            return false;
        }
    }

    // Método para obtener todas las citas
    public List<Cita> obtenerTodasLasCitas() {
        List<Cita> citas = new ArrayList<>();
        String query = "SELECT * FROM cita";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                Cita cita = new Cita(
                        resultSet.getInt("idCita"),
                        resultSet.getDate("fecha"),
                        resultSet.getTime("hora"),
                        resultSet.getString("estado"),
                        resultSet.getInt("idPaciente"),
                        resultSet.getInt("idMedico")
                );
                citas.add(cita);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener las citas: " + e.getMessage());
        }
        return citas;
    }

    // Método para obtener las citas de un paciente por su id
    public List<Cita> obtenerCitasPorPaciente(int idPaciente) {
        List<Cita> citas = new ArrayList<>();
        String query = "SELECT * FROM cita WHERE idPaciente = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idPaciente);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Cita cita = new Cita(
                            resultSet.getInt("idCita"),
                            resultSet.getDate("fecha"),
                            resultSet.getTime("hora"),
                            resultSet.getString("estado"),
                            resultSet.getInt("idPaciente"),
                            resultSet.getInt("idMedico")
                    );
                    citas.add(cita);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener las citas del paciente: " + e.getMessage());
        }
        return citas;
    }

    // Método para obtener las citas de un médico por su id
    public List<Cita> obtenerCitasPorMedico(int idMedico) {
        List<Cita> citas = new ArrayList<>();
        String query = "SELECT * FROM cita WHERE idMedico = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idMedico);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Cita cita = new Cita(
                            resultSet.getInt("idCita"),
                            resultSet.getDate("fecha"),
                            resultSet.getTime("hora"),
                            resultSet.getString("estado"),
                            resultSet.getInt("idPaciente"),
                            resultSet.getInt("idMedico")
                    );
                    citas.add(cita);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener las citas del médico: " + e.getMessage());
        }
        return citas;
    }

    // Método para cambiar el estado de la cita a "completada"
    public boolean cambiarEstadoCompletada(int idCita) {
        String query = "UPDATE cita SET estado = 'completada' WHERE idCita = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idCita);
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error al cambiar el estado de la cita a completada: " + e.getMessage());
            return false;
        }
    }

    // Método para cambiar el estado de la cita a "cancelada"
    public boolean cambiarEstadoCancelada(int idCita) {
        String query = "UPDATE cita SET estado = 'cancelada' WHERE idCita = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idCita);
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error al cambiar el estado de la cita a cancelada: " + e.getMessage());
            return false;
        }
    }

    // Método para eliminar una cita
    public boolean eliminarCita(int idCita) {
        String query = "DELETE FROM cita WHERE idCita = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idCita);
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar la cita: " + e.getMessage());
            return false;
        }
    }

    // Método para obtener una cita por ID
    public Cita obtenerCitaPorId(int idCita) {
        String query = "SELECT * FROM cita WHERE idCita = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idCita);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Cita(
                            resultSet.getInt("idCita"),
                            resultSet.getDate("fecha"),
                            resultSet.getTime("hora"),
                            resultSet.getString("estado"),
                            resultSet.getInt("idPaciente"),
                            resultSet.getInt("idMedico")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener la cita por ID: " + e.getMessage());
        }
        return null;
    }
}
