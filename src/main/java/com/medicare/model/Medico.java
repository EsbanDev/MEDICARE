package com.medicare.model;

public class Medico {
    private int idMedico;
    private String nombre;
    private String especialidad;
    private String telefono;
    private int idUsuario; // Relación con el Usuario
    
    // Constructor
    public Medico(String nombre, String especialidad, String telefono, int idUsuario) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.idUsuario = idUsuario;
    }

    // Constructor con todos los parámetros
    public Medico(int idMedico, String nombre, String especialidad, String telefono, int idUsuario) {
        this.idMedico = idMedico;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.idUsuario = idUsuario;
    }

    // Getters y Setters
    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    // Método toString (opcional)
    @Override
    public String toString() {
        return "Medico [idMedico=" + idMedico + ", nombre=" + nombre + ", especialidad=" + especialidad + ", telefono=" + telefono + "]";
    }
}

