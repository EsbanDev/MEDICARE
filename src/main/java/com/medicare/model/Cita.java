package com.medicare.model;

import java.sql.Date;
import java.sql.Time;

public class Cita {
    private int idCita;
    private Date fecha;
    private Time hora;
    private String estado;  // 'pendiente', 'completada', 'cancelada'
    private int idPaciente; // Relación con el Paciente
    private int idMedico;   // Relación con el Médico

    // Constructor
    public Cita(Date fecha, Time hora, String estado, int idPaciente, int idMedico) {
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
    }
    
    // Constructor con todos los parámetros
    public Cita(int idCita, Date fecha, Time hora, String estado, int idPaciente, int idMedico) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
    }

    // Getters y Setters
    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Time getHora() {
        return hora;
    }

    public void setHora(Time hora) {
        this.hora = hora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }

    // Método toString (opcional)
    @Override
    public String toString() {
        return "Cita [idCita=" + idCita + ", fecha=" + fecha + ", hora=" + hora + ", estado=" + estado + ", idPaciente=" + idPaciente + ", idMedico=" + idMedico + "]";
    }
}



