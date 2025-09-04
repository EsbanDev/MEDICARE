package com.medicare.controller;

import com.medicare.model.Paciente;
import com.medicare.model.dao.PacienteDAO;

import java.sql.Date;
import java.util.List;

public class PacienteController {

    private final PacienteDAO pacienteDAO;

    public PacienteController() {
        this.pacienteDAO = new PacienteDAO();
    }

    // Registrar un nuevo paciente
    public boolean registrarPaciente(String nombre, String dni, Date fechaNacimiento, String telefono) {
        Paciente nuevoPaciente = new Paciente(nombre, dni, fechaNacimiento, telefono);
        return pacienteDAO.crearPaciente(nuevoPaciente);
    }

    // Consultar un paciente por su DNI
    public Paciente consultarPacientePorDni(String dni) {
        return pacienteDAO.obtenerPacientePorDni(dni);
    }

    // Actualizar la información de un paciente
    public boolean actualizarPaciente(int idPaciente, String nombre, String dni, Date fechaNacimiento, String telefono) {
        Paciente pacienteActualizado = new Paciente(idPaciente, nombre, dni, fechaNacimiento, telefono);
        return pacienteDAO.actualizarPaciente(pacienteActualizado);
    }

    // Eliminar un paciente
    public boolean eliminarPaciente(int idPaciente) {
        return pacienteDAO.eliminarPaciente(idPaciente);
    }

    // Listar todos los pacientes
    public List<Paciente> listarPacientes() {
        return pacienteDAO.obtenerTodosLosPacientes();
    }
    
    // Obtener pacientes por búsqueda
    public List<Paciente> obtenerPaciente(String busqueda) {
        return pacienteDAO.obtenerPaciente(busqueda);
    }
    
    // Obtener pacientes por Id
    public Paciente obtenerPacientePorId(int idPaciente) {
        return pacienteDAO.obtenerPacientePorId(idPaciente);
    }
}
