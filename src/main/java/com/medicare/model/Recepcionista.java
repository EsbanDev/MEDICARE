package com.medicare.model;

public class Recepcionista {
    private int idRecepcionista;
    private String nombre;
    private String telefono;
    private int idUsuario; // Relación con el Usuario
    
    // Constructor
    public Recepcionista(String nombre, String telefono, int idUsuario) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.idUsuario = idUsuario;
    }

    // Constructor con todos los parámetros
    public Recepcionista(int idRecepcionista, String nombre, String telefono, int idUsuario) {
        this.idRecepcionista = idRecepcionista;
        this.nombre = nombre;
        this.telefono = telefono;
        this.idUsuario = idUsuario;
    }

    // Getters y Setters
    public int getIdRecepcionista() {
        return idRecepcionista;
    }

    public void setIdRecepcionista(int idRecepcionista) {
        this.idRecepcionista = idRecepcionista;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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
        return "Recepcionista [idRecepcionista=" + idRecepcionista + ", nombre=" + nombre + ", telefono=" + telefono + "]";
    }
}

