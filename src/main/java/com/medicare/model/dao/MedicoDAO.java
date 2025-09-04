package com.medicare.model.dao;

import com.medicare.model.Medico;
import com.medicare.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAO {

    // Crear un nuevo médico
    public boolean crearMedico(Medico medico) {
        String query = "INSERT INTO medico (nombre, especialidad, telefono, idUsuario) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, medico.getNombre());
            stmt.setString(2, medico.getEspecialidad());
            stmt.setString(3, medico.getTelefono());
            stmt.setInt(4, medico.getIdUsuario());

            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error al crear el médico: " + e.getMessage());
            return false;
        }
    }

    // Obtener todos los médicos
    public List<Medico> obtenerTodosLosMedicos() {
        List<Medico> medicos = new ArrayList<>();
        String query = "SELECT * FROM medico";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Medico medico = new Medico(
                        rs.getInt("idMedico"),
                        rs.getString("nombre"),
                        rs.getString("especialidad"),
                        rs.getString("telefono"),
                        rs.getInt("idUsuario")
                );
                medicos.add(medico);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener los médicos: " + e.getMessage());
        }
        return medicos;
    }

    // Obtener un médico por su ID
    public Medico obtenerMedicoPorId(int idMedico) {
        String query = "SELECT * FROM medico WHERE idMedico = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, idMedico);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Medico(
                            rs.getInt("idMedico"),
                            rs.getString("nombre"),
                            rs.getString("especialidad"),
                            rs.getString("telefono"),
                            rs.getInt("idUsuario")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener el médico por ID: " + e.getMessage());
        }
        return null;
    }
    
    // Obtener un medico por búsqueda
    public List<Medico> obtenerMedico(String busqueda) {
        String sql = "SELECT * FROM medico WHERE nombre LIKE ? OR nombre LIKE ?";
        List<Medico> medicos = new ArrayList<>();
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setString(1, busqueda + "%");
            statement.setString(2, "% " + busqueda + "%");

            ResultSet rs = statement.executeQuery();
            
            while (rs.next()) {
                Medico medico = new Medico(
                    rs.getInt("idMedico"),
                    rs.getString("nombre"),
                    rs.getString("especialidad"),
                    rs.getString("telefono"),
                    rs.getInt("idUsuario")
                );
                medicos.add(medico);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return medicos;
    }
    
    // Obtener un médico por su idUsuario
    public Medico obtenerMedicoPorIdUsuario(int idUsuario) {
        String query = "SELECT * FROM medico WHERE idUsuario = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, idUsuario);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Medico(
                            rs.getInt("idMedico"),
                            rs.getString("nombre"),
                            rs.getString("especialidad"),
                            rs.getString("telefono"),
                            rs.getInt("idUsuario")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener el médico por idUsuario: " + e.getMessage());
        }
        return null;
    }

    // Actualizar los detalles de un médico
    public boolean actualizarMedico(Medico medico) {
        String query = "UPDATE medico SET nombre = ?, especialidad = ?, telefono = ? WHERE idMedico = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, medico.getNombre());
            stmt.setString(2, medico.getEspecialidad());
            stmt.setString(3, medico.getTelefono());
            stmt.setInt(4, medico.getIdMedico());

            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar el médico: " + e.getMessage());
            return false;
        }
    }

    // Eliminar un médico
    public boolean eliminarMedico(int idMedico) {
        String query = "DELETE FROM medico WHERE idMedico = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, idMedico);
            int result = stmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar el médico: " + e.getMessage());
            return false;
        }
    }

    // Obtener médicos por especialidad
    public List<Medico> obtenerMedicosPorEspecialidad(String especialidad) {
        List<Medico> medicos = new ArrayList<>();
        String query = "SELECT * FROM medico WHERE especialidad = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, especialidad);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Medico medico = new Medico(
                            rs.getInt("idMedico"),
                            rs.getString("nombre"),
                            rs.getString("especialidad"),
                            rs.getString("telefono"),
                            rs.getInt("idUsuario")
                    );
                    medicos.add(medico);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener médicos por especialidad: " + e.getMessage());
        }
        return medicos;
    }

    // Verificar si un médico ya existe (por nombre)
    public boolean verificarExistenciaMedico(String nombre) {
        String query = "SELECT * FROM medico WHERE nombre = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, nombre);
            
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next(); // Si existe al menos un resultado, el médico ya existe
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar la existencia del médico: " + e.getMessage());
        }
        return false;
    }
    
    // Verificar existencia de edit medico
    public boolean verificarExistenciaEditMedico(String nombre) {
        String sql = "SELECT COUNT(*) FROM medico WHERE nombre = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()){
                    return rs.getInt(1) > 1;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
