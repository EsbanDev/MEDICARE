package com.medicare.model;

import java.sql.Date;

public class Paciente {
    private int idPaciente;
    private String nombre;
    private String dni;
    private Date fechaNacimiento;
    private String telefono;

    // Constructor 
    public Paciente(String nombre, String dni, Date fechaNacimiento, String telefono) {
        this.nombre = nombre;
        this.dni = dni;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
    }
    
    // Constructor para parámetros
    public Paciente(int idPaciente, String nombre, String dni, Date fechaNacimiento, String telefono) {
        this.idPaciente = idPaciente;
        this.nombre = nombre;
        this.dni = dni;
        this.fechaNacimiento = fechaNacimiento;
        this.telefono = telefono;
    }

    // Getters y Setters
    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    // Método toString (opcional)
    @Override
    public String toString() {
        return "Paciente [idPaciente=" + idPaciente + ", nombre=" + nombre + ", dni=" + dni + ", fechaNacimiento=" + fechaNacimiento + ", telefono=" + telefono + "]";
    }
}


