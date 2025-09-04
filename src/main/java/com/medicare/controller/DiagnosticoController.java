package com.medicare.controller;

import com.medicare.model.Diagnostico;
import com.medicare.model.dao.DiagnosticoDAO;

import java.util.List;

public class DiagnosticoController {
    
    private final DiagnosticoDAO diagnosticoDAO;

    public DiagnosticoController() {
        this.diagnosticoDAO = new DiagnosticoDAO();
    }

    // Crear un nuevo diagnóstico
    public boolean crearDiagnostico(String descripcion, String receta, int idCita) {
        Diagnostico nuevoDiagnostico = new Diagnostico(descripcion, receta, idCita);
        return diagnosticoDAO.insertarDiagnostico(nuevoDiagnostico);
    }

    // Obtener todos los diagnósticos
    public List<Diagnostico> obtenerTodosDiagnosticos() {
        return diagnosticoDAO.obtenerTodosLosDiagnosticos();
    }

    // Obtener diagnóstico por ID
    public Diagnostico obtenerDiagnosticoPorId(int idDiagnostico) {
        return diagnosticoDAO.obtenerDiagnosticoPorId(idDiagnostico);
    }

    // Obtener diagnóstico por Cita
    public Diagnostico obtenerDiagnosticoPorCita(int idCita) {
        return diagnosticoDAO.obtenerDiagnosticoPorCita(idCita);
    }

    // Actualizar diagnóstico
    public boolean actualizarDiagnostico(int idDiagnostico, String descripcion, String receta, int idCita) {
        Diagnostico diagnosticoActualizado = new Diagnostico(idDiagnostico, descripcion, receta, idCita); // El idCita no se actualizará
        return diagnosticoDAO.actualizarDiagnostico(diagnosticoActualizado);
    }

    // Eliminar diagnóstico
    public boolean eliminarDiagnostico(int idDiagnostico) {
        return diagnosticoDAO.eliminarDiagnostico(idDiagnostico);
    }
}

