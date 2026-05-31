package com.enlatados.models;

import java.time.LocalDate;

public class Caja {

    // ── atributos
    private int correlativo;           // número único autogenerado (1, 2, 3...)
    private LocalDate fechaIngreso;    // fecha en que se hizo push a la pila

    // ── constructor vacío para spring boot
    public Caja() {}

    // ── constructor con parámetros (usado al hacer push en la pila)
    public Caja(int correlativo, LocalDate fechaIngreso) {
        this.correlativo = correlativo;
        this.fechaIngreso = fechaIngreso;
    }

    // ── getters
    public int getCorrelativo() { return correlativo; }
    public LocalDate getFechaIngreso() { return fechaIngreso; }

    // ── setters
    public void setCorrelativo(int correlativo) { this.correlativo = correlativo; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }

    // ── metodo to string
    @Override
    public String toString() {
        return "Caja{correlativo=" + correlativo +
                ", fechaIngreso=" + fechaIngreso + '}';
    }
}