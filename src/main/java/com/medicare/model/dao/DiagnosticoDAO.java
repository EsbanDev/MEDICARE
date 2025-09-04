package com.medicare.model.dao;

import com.medicare.model.Diagnostico;
import com.medicare.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiagnosticoDAO {

    // Insertar un nuevo diagnóstico
    public boolean insertarDiagnostico(Diagnostico diagnostico) {
        String sql = "INSERT INTO diagnostico (descripcion, receta, idCita) VALUES (?, ?, ?)";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, diagnostico.getDescripcion());
            statement.setString(2, diagnostico.getReceta());
            statement.setInt(3, diagnostico.getIdCita());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar diagnóstico: " + e.getMessage());
        }
        return false;
    }

    // Obtener todos los diagnósticos
    public List<Diagnostico> obtenerTodosLosDiagnosticos() {
        List<Diagnostico> diagnosticos = new ArrayList<>();
        String sql = "SELECT * FROM diagnostico";

        try (Connection connection = DatabaseConfig.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Diagnostico diagnostico = new Diagnostico(
                        resultSet.getInt("idDiagnostico"),
                        resultSet.getString("descripcion"),
                        resultSet.getString("receta"),
                        resultSet.getInt("idCita")
                );
                diagnosticos.add(diagnostico);
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener todos los diagnósticos: " + e.getMessage());
        }
        return diagnosticos;
    }

    // Obtener un diagnóstico por ID
    public Diagnostico obtenerDiagnosticoPorId(int idDiagnostico) {
        String sql = "SELECT * FROM diagnostico WHERE idDiagnostico = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, idDiagnostico);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Diagnostico(
                            resultSet.getInt("idDiagnostico"),
                            resultSet.getString("descripcion"),
                            resultSet.getString("receta"),
                            resultSet.getInt("idCita")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener diagnóstico por ID: " + e.getMessage());
        }
        return null;
    }

    // Obtener un diagnóstico por Cita
    public Diagnostico obtenerDiagnosticoPorCita(int idCita) {
        String sql = "SELECT * FROM diagnostico WHERE idCita = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, idCita);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Diagnostico(
                            resultSet.getInt("idDiagnostico"),
                            resultSet.getString("descripcion"),
                            resultSet.getString("receta"),
                            resultSet.getInt("idCita")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener diagnóstico por Cita: " + e.getMessage());
        }
        return null;
    }

    // Actualizar un diagnóstico
    public boolean actualizarDiagnostico(Diagnostico diagnostico) {
        String sql = "UPDATE diagnostico SET descripcion = ?, receta = ? WHERE idDiagnostico = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, diagnostico.getDescripcion());
            statement.setString(2, diagnostico.getReceta());
            statement.setInt(3, diagnostico.getIdDiagnostico());

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar diagnóstico: " + e.getMessage());
        }
        return false;
    }

    // Eliminar un diagnóstico
    public boolean eliminarDiagnostico(int idDiagnostico) {
        String sql = "DELETE FROM diagnostico WHERE idDiagnostico = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, idDiagnostico);
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar diagnóstico: " + e.getMessage());
        }
        return false;
    }
}
