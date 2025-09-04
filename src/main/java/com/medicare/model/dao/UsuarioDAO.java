package com.medicare.model.dao;

import com.medicare.model.Usuario;
import com.medicare.config.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public boolean crearUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuario (username, password, rol) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getUsername());
            stmt.setString(2, usuario.getPassword());
            stmt.setString(3, usuario.getRol());

            int filasAfectadas = stmt.executeUpdate();
            return filasAfectadas > 0;  // Retorna true si se insertó correctamente
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Obtener un usuario por búsqueda
    public List<Usuario> obtenerUsuario(String busqueda) {
        String sql = "SELECT * FROM usuario WHERE username LIKE ? OR username LIKE ?";
        List<Usuario> usuarios = new ArrayList<>();
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setString(1, busqueda + "%");
            statement.setString(2, "% " + busqueda + "%");

            ResultSet resultSet = statement.executeQuery();
            
            while (resultSet.next()) {
                Usuario usuario = new Usuario(
                    resultSet.getInt("idUsuario"),
                    resultSet.getString("username"),
                    resultSet.getString("password"),
                    resultSet.getString("rol")
                );
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuarios;
    }

    // Obtener un usuario por su ID
    public Usuario obtenerUsuarioPorId(int idUsuario) {
        String sql = "SELECT * FROM usuario WHERE idUsuario = ?";
        Usuario usuario = null;
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setInt(1, idUsuario);
            ResultSet resultSet = statement.executeQuery();
            
            if (resultSet.next()) {
                usuario = new Usuario(
                    resultSet.getInt("idUsuario"),
                    resultSet.getString("username"),
                    resultSet.getString("password"),
                    resultSet.getString("rol")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }

    // Obtener un usuario por su nombre de usuario
    public Usuario obtenerUsuarioPorUsername(String username) {
        String sql = "SELECT * FROM usuario WHERE username = ?";
        Usuario usuario = null;
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setString(1, username);
            ResultSet resultSet = statement.executeQuery();
            
            if (resultSet.next()) {
                usuario = new Usuario(
                    resultSet.getInt("idUsuario"),
                    resultSet.getString("username"),
                    resultSet.getString("password"),
                    resultSet.getString("rol")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuario;
    }

    // Eliminar un usuario por su ID
    public boolean eliminarUsuario(int idUsuario) {
        String sql = "DELETE FROM usuario WHERE idUsuario = ?";
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setInt(1, idUsuario);
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Obtener todos los usuarios
    public List<Usuario> obtenerTodosLosUsuarios() {
        String sql = "SELECT * FROM usuario";
        List<Usuario> usuarios = new ArrayList<>();
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            ResultSet resultSet = statement.executeQuery();
            
            while (resultSet.next()) {
                Usuario usuario = new Usuario(
                    resultSet.getInt("idUsuario"),
                    resultSet.getString("username"),
                    resultSet.getString("password"),
                    resultSet.getString("rol")
                );
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuarios;
    }

    // Verificar si las credenciales son válidas para el login
    public boolean esLoginValido(String username, String password) {
        String sql = "SELECT * FROM usuario WHERE username = ? AND password = ?";
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setString(1, username);
            statement.setString(2, password);
            ResultSet resultSet = statement.executeQuery();
            
            return resultSet.next(); // Si se encuentra un usuario con las credenciales, es válido
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Obtener usuarios por su rol
    public List<Usuario> obtenerUsuariosPorRol(String rol) {
        String sql = "SELECT * FROM usuario WHERE rol = ?";
        List<Usuario> usuarios = new ArrayList<>();
        
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            
            statement.setString(1, rol);
            ResultSet resultSet = statement.executeQuery();
            
            while (resultSet.next()) {
                Usuario usuario = new Usuario(
                    resultSet.getInt("idUsuario"),
                    resultSet.getString("username"),
                    resultSet.getString("password"),
                    resultSet.getString("rol")
                );
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usuarios;
    }
}
