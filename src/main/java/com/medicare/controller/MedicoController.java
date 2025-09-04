package com.medicare.controller;

import com.medicare.model.Medico;
import com.medicare.model.dao.MedicoDAO;

import java.util.List;

public class MedicoController {

    private final MedicoDAO medicoDAO;

    // Constructor
    public MedicoController() {
        this.medicoDAO = new MedicoDAO();
    }

    // Crear un nuevo médico
    public boolean crearMedico(String nombre, String especialidad, String telefono, int idUsuario) {
        Medico nuevoMedico = new Medico(nombre, especialidad, telefono, idUsuario);
        return medicoDAO.crearMedico(nuevoMedico);
    }

    // Obtener todos los médicos
    public List<Medico> obtenerTodosLosMedicos() {
        return medicoDAO.obtenerTodosLosMedicos();
    }
    
    // Obtener médicos por su búsqueda
    public List<Medico> obtenerMedico(String nombre) {
        return medicoDAO.obtenerMedico(nombre);
    }
    
    // Obtener un médico por su ID
    public Medico obtenerMedicoPorId(int idMedico) {
        return medicoDAO.obtenerMedicoPorId(idMedico);
    }

    // Obtener un médico por su idUsuario
    public Medico obtenerMedicoPorIdUsuario(int idUsuario) {
        return medicoDAO.obtenerMedicoPorIdUsuario(idUsuario);
    }
    
    // Actualizar un recepcionista
    public boolean actualizarMedico(int idMedico, String nombre, String especialidad, String telefono, int idUsuario) {
        Medico medico = new Medico(idMedico, nombre, especialidad, telefono, idUsuario);
        return medicoDAO.actualizarMedico(medico);
    }


    // Eliminar un médico
    public boolean eliminarMedico(int idMedico) {
        return medicoDAO.eliminarMedico(idMedico);
    }

    // Obtener médicos por especialidad
    public List<Medico> obtenerMedicosPorEspecialidad(String especialidad) {
        return medicoDAO.obtenerMedicosPorEspecialidad(especialidad);
    }

    // Verificar si un médico ya existe
    public boolean verificarExistenciaMedico(String nombre) {
        return medicoDAO.verificarExistenciaMedico(nombre);
    }
    
    // Verificar si más de un médico ya existe para edit
    public boolean verificarExistenciaEditMedico(String nombre) {
        return medicoDAO.verificarExistenciaEditMedico(nombre);
    }
}
