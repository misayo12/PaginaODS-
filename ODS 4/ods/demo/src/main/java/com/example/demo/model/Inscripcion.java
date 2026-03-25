package com.example.demo.model;

public class Inscripcion {

    private String nombreCompleto;
    private String correo;
    private String motivo;


    public Inscripcion() {}

    public Inscripcion(String nombreCompleto, String correo, String motivo, String curso) {
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.motivo = motivo;

    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }


}