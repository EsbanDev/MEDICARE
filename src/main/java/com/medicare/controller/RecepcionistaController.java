package com.medicare.controller;

import com.medicare.model.Recepcionista;
import com.medicare.model.dao.RecepcionistaDAO;
import java.util.List;

public class RecepcionistaController {

    private final RecepcionistaDAO recepcionistaDAO;

    public RecepcionistaController() {
        recepcionistaDAO = new RecepcionistaDAO();
    }

    // Crear un nuevo recepcionista
    public boolean crearRecepcionista(String nombre, String telefono, int idUsuario) {
        Recepcionista nuevoRecepcionista = new Recepcionista(nombre, telefono, idUsuario);
        return recepcionistaDAO.crearRecepcionista(nuevoRecepcionista);
    }

    // Obtener todos los recepcionistas
    public List<Recepcionista> obtenerTodosLosRecepcionistas() {
        return recepcionistaDAO.obtenerTodosLosRecepcionistas();
    }

    // Obtener recepcionista por ID
    public Recepcionista obtenerRecepcionistaPorId(int idRecepcionista) {
        return recepcionistaDAO.obtenerRecepcionistaPorId(idRecepcionista);
    }
    
    // Obtener recepcionista por IDUsuario
    public Recepcionista obtenerRecepcionistaPorIdUsuario(int idUsuario) {
        return recepcionistaDAO.obtenerRecepcionistaPorIdUsuario(idUsuario);
    }

    // Actualizar un recepcionista
    public boolean actualizarRecepcionista(int idMedico, String nombre, String telefono, int idUsuario) {
        Recepcionista recepcionista = new Recepcionista(idMedico, nombre, telefono, idUsuario);
        return recepcionistaDAO.actualizarRecepcionista(recepcionista);
    }

    // Eliminar un recepcionista
    public boolean eliminarRecepcionista(int idRecepcionista) {
        return recepcionistaDAO.eliminarRecepcionista(idRecepcionista);
    }

    // Verificar existencia de recepcionista
    public boolean verificarExistenciaRecepcionista(String nombre) {
        return recepcionistaDAO.verificarExistenciaRecepcionista(nombre);
    }
    
    // Verificar existencia de edit recepcionista
    public boolean verificarExistenciaEditRecepcionista(String nombre) {
        return recepcionistaDAO.verificarExistenciaEditRecepcionista(nombre);
    }
}

