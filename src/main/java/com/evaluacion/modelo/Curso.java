package com.evaluacion.modelo;

public class Curso {
    private String nombre;
    private int creditos;
    private String horario;

    public Curso(String nombre, int creditos, String horario) {
        this.nombre = nombre;
        this.creditos = creditos;
        this.horario = horario;
    }

    public int getCreditos() {
        return creditos;
    }

    public String getHorario() {
        return horario;
    }

    public String getNombre() {
        return nombre;
    }
}
