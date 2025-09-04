package com.medicare.controller;

import com.medicare.model.Usuario;
import com.medicare.model.dao.UsuarioDAO;
import java.util.List;

public class UsuarioController {

    private final UsuarioDAO usuarioDAO;

    // Constructor
    public UsuarioController() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public boolean crearUsuario(String username, String password, String rol) {
        // Verificar si el nombre de usuario ya existe
        Usuario usuarioExistente = usuarioDAO.obtenerUsuarioPorUsername(username);
        if (usuarioExistente != null) {
            // El usuario ya existe, no se puede crear uno nuevo con el mismo username
            return false;
        }

        // Crear el nuevo usuario
        Usuario nuevoUsuario = new Usuario(username, password, rol);
        // Llamar al método adecuado del DAO
        return usuarioDAO.crearUsuario(nuevoUsuario);  
    }

    // Obtener usuario por búsqueda
    public List<Usuario> obtenerUsuario(String busqueda) {
        return usuarioDAO.obtenerUsuario(busqueda);
    }
    
    // Obtener usuario por ID
    public Usuario obtenerUsuarioPorId(int idUsuario) {
        return usuarioDAO.obtenerUsuarioPorId(idUsuario);
    }

    // Obtener usuario por nombre de usuario (para login o validación)
    public Usuario obtenerUsuarioPorUsername(String username) {
        return usuarioDAO.obtenerUsuarioPorUsername(username);
    }

    // Eliminar un usuario
    public boolean eliminarUsuario(int idUsuario) {
        return usuarioDAO.eliminarUsuario(idUsuario);
    }

    // Validar el login del usuario
    public boolean validarLogin(String username, String password) {
        Usuario usuario = usuarioDAO.obtenerUsuarioPorUsername(username);
        return usuario != null && usuario.getPassword().equals(password);    
    }

    // Obtener todos los usuarios (para el administrador)
    public List<Usuario> obtenerTodosLosUsuarios() {
        return usuarioDAO.obtenerTodosLosUsuarios();
    }

    // Obtener usuarios por rol (por ejemplo, médicos, recepcionistas)
    public List<Usuario> obtenerUsuariosPorRol(String rol) {
        return usuarioDAO.obtenerUsuariosPorRol(rol);
    }
}






