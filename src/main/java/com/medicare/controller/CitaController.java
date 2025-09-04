package com.medicare.controller;

import com.medicare.model.Cita;
import com.medicare.model.dao.CitaDAO;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

public class CitaController {
    
    private final CitaDAO citaDAO;

    // Constructor
    public CitaController() {
        citaDAO = new CitaDAO();
    }

    // Método para crear una cita
    public boolean crearCita(Date fecha, Time hora, String estado, int idPaciente, int idMedico) {
        Cita cita = new Cita(fecha, hora, estado, idPaciente, idMedico);
        return citaDAO.insertarCita(cita);
    }

    // Método para obtener todas las citas
    public List<Cita> obtenerTodasLasCitas() {
        return citaDAO.obtenerTodasLasCitas();
    }

    // Método para obtener las citas de un paciente
    public List<Cita> obtenerCitasPorPaciente(int idPaciente) {
        return citaDAO.obtenerCitasPorPaciente(idPaciente);
    }

    // Método para obtener las citas de un médico
    public List<Cita> obtenerCitasPorMedico(int idMedico) {
        return citaDAO.obtenerCitasPorMedico(idMedico);
    }

    // Método para cambiar el estado de la cita a "completada"
    public boolean cambiarEstadoCompletada(int idCita) {
        return citaDAO.cambiarEstadoCompletada(idCita);
    }

    // Método para cambiar el estado de la cita a "cancelada"
    public boolean cambiarEstadoCancelada(int idCita) {
        return citaDAO.cambiarEstadoCancelada(idCita);
    }

    // Método para eliminar una cita
    public boolean eliminarCita(int idCita) {
        return citaDAO.eliminarCita(idCita);
    }

    // Método para obtener una cita por ID
    public Cita obtenerCitaPorId(int idCita) {
        return citaDAO.obtenerCitaPorId(idCita);
    }
}

