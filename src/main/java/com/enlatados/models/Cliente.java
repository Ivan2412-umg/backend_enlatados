package com.enlatados.models;

public class Cliente {

    // ── atributos
    private long dpi;               // llave del árbol AVL (CUI)
    private String nombre;          // nombre del cliente
    private String apellidos;       // apellidos del cliente
    private String numeroTelefono;  // teléfono de contacto
    private String direccion;       // dirección física del cliente

    // ── constructor vacío para spring boot
    public Cliente() {}

    // ── constructor con parámetros (usado en carga CSV y creación manual)
    public Cliente(long dpi, String nombre, String apellidos,
                   String numeroTelefono, String direccion) {
        this.dpi = dpi;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.numeroTelefono = numeroTelefono;
        this.direccion = direccion;
    }

    // ── getters
    public long getDpi() { return dpi; }
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getNumeroTelefono() { return numeroTelefono; }
    public String getDireccion() { return direccion; }

    // ── setters
    public void setDpi(long dpi) { this.dpi = dpi; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public void setNumeroTelefono(String numeroTelefono) { this.numeroTelefono = numeroTelefono; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    // ── metodo to string
    @Override
    public String toString() {
        return "Cliente{dpi=" + dpi +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", numeroTelefono='" + numeroTelefono + '\'' +
                ", direccion='" + direccion + '\'' + '}';
    }
}