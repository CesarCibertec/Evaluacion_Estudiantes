package com.evaluacion.modelo;

public class Estudiante {
    private String nombre;
    private boolean esNuevo;
    private boolean tieneBeca;

    public Estudiante(String nombre, boolean esNuevo, boolean tieneBeca) {
        this.nombre = nombre;
        this.esNuevo = esNuevo;
        this.tieneBeca = tieneBeca;
    }

    public boolean isEsNuevo() {
        return esNuevo;
    }

    public boolean isTieneBeca() {
        return tieneBeca;
    }
}
