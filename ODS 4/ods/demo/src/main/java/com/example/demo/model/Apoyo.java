package com.example.demo.model;

public class Apoyo {

    private String nombre;
    private String edad;
    private String nivel;
    private String materia;
    private boolean abandono;
    private String tipo;

    public Apoyo() {}

    public Apoyo(String nombre, String edad, String nivel, String materia, boolean abandono, String tipo) {
        this.nombre = nombre;
        this.edad = edad;
        this.nivel = nivel;
        this.materia = materia;
        this.abandono = abandono;
        this.tipo = tipo;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEdad() { return edad; }
    public void setEdad(String edad) { this.edad = edad; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public String getMateria() { return materia; }
    public void setMateria(String materia) { this.materia = materia; }

    public boolean isAbandono() { return abandono; }
    public void setAbandono(boolean abandono) { this.abandono = abandono; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}