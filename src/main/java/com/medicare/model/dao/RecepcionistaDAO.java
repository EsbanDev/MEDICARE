package com.medicare.model.dao;

import com.medicare.model.Recepcionista;
import com.medicare.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecepcionistaDAO {

    // Crear un nuevo recepcionista
    public boolean crearRecepcionista(Recepcionista recepcionista) {
        String sql = "INSERT INTO recepcionista (nombre, telefono, idUsuario) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, recepcionista.getNombre());
            stmt.setString(2, recepcionista.getTelefono());
            stmt.setInt(3, recepcionista.getIdUsuario());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Obtener todos los recepcionistas
    public List<Recepcionista> obtenerTodosLosRecepcionistas() {
        List<Recepcionista> recepcionistas = new ArrayList<>();
        String sql = "SELECT * FROM recepcionista";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Recepcionista recepcionista = new Recepcionista(
                        rs.getInt("idRecepcionista"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getInt("idUsuario")
                );
                recepcionistas.add(recepcionista);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return recepcionistas;
    }

    // Obtener recepcionista por id
    public Recepcionista obtenerRecepcionistaPorId(int idRecepcionista) {
        String sql = "SELECT * FROM recepcionista WHERE idRecepcionista = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idRecepcionista);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Recepcionista(
                            rs.getInt("idRecepcionista"),
                            rs.getString("nombre"),
                            rs.getString("telefono"),
                            rs.getInt("idUsuario")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Obtener recepcionista por idUsuario
    public Recepcionista obtenerRecepcionistaPorIdUsuario(int idUsuario) {
        String sql = "SELECT * FROM recepcionista WHERE idUsuario = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Recepcionista(
                            rs.getInt("idRecepcionista"),
                            rs.getString("nombre"),
                            rs.getString("telefono"),
                            rs.getInt("idUsuario")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Actualizar recepcionista
    public boolean actualizarRecepcionista(Recepcionista recepcionista) {
        String sql = "UPDATE recepcionista SET nombre = ?, telefono = ? WHERE idRecepcionista = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, recepcionista.getNombre());
            stmt.setString(2, recepcionista.getTelefono());
            stmt.setInt(3, recepcionista.getIdRecepcionista());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Eliminar recepcionista
    public boolean eliminarRecepcionista(int idRecepcionista) {
        String sql = "DELETE FROM recepcionista WHERE idRecepcionista = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idRecepcionista);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Verificar existencia de recepcionista
    public boolean verificarExistenciaRecepcionista(String nombre) {
        String sql = "SELECT * FROM recepcionista WHERE nombre = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Verificar existencia de edit recepcionista
    public boolean verificarExistenciaEditRecepcionista(String nombre) {
        String sql = "SELECT COUNT(*) FROM recepcionista WHERE nombre = ?";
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
