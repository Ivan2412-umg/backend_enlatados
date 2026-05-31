package com.enlatados.models;

public class Repartidor {

    // ── atributos
    private long dpi;              // llave única del repartidor (CUI)
    private String nombre;
    private String apellidos;
    private String tipoLicencia;
    private String numeroTelefono;

    // ── constructor vacío para spring boot
    public Repartidor() {}

    // ── constructor con parámetros (usado en carga CSV y creación manual)
    public Repartidor(long dpi, String nombre, String apellidos,
                      String tipoLicencia, String numeroTelefono) {
        this.dpi = dpi;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.tipoLicencia = tipoLicencia;
        this.numeroTelefono = numeroTelefono;
    }

    // ── getters
    public long getDpi() { return dpi; }
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getTipoLicencia() { return tipoLicencia; }
    public String getNumeroTelefono() { return numeroTelefono; }

    // ── setters
    public void setDpi(long dpi) { this.dpi = dpi; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public void setTipoLicencia(String tipoLicencia) { this.tipoLicencia = tipoLicencia; }
    public void setNumeroTelefono(String numeroTelefono) { this.numeroTelefono = numeroTelefono; }

    // ── metodo to string
    @Override
    public String toString() {
        return "Repartidor{dpi=" + dpi +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", tipoLicencia='" + tipoLicencia + '\'' +
                ", numeroTelefono='" + numeroTelefono + '\'' + '}';
    }
}