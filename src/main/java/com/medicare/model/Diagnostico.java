package com.medicare.model;

public class Diagnostico {
    private int idDiagnostico;
    private String descripcion;
    private String receta; // Receta médica, puede ser null
    private int idCita;    // Relación con la Cita
    
    // Constructor
    public Diagnostico(String descripcion, String receta, int idCita) {
        this.descripcion = descripcion;
        this.receta = receta;
        this.idCita = idCita;
    }

    // Constructor con todos los parámetros
    public Diagnostico(int idDiagnostico, String descripcion, String receta, int idCita) {
        this.idDiagnostico = idDiagnostico;
        this.descripcion = descripcion;
        this.receta = receta;
        this.idCita = idCita;
    }

    // Getters y Setters
    public int getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(int idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getReceta() {
        return receta;
    }

    public void setReceta(String receta) {
        this.receta = receta;
    }

    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    // Método toString (opcional)
    @Override
    public String toString() {
        return "Diagnostico [idDiagnostico=" + idDiagnostico + ", descripcion=" + descripcion + ", receta=" + receta + ", idCita=" + idCita + "]";
    }
}
