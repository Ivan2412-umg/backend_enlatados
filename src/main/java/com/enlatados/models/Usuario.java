package com.enlatados.models;

public class Usuario {

    // ── atributos
    private int id;              // Llave única del usuario
    private String nombre;       // Nombre del usuario
    private String apellidos;    // Apellidos del usuario
    private String contrasena;   // Contraseña para login

 // ── constructor vacion para spring boot
    public Usuario() {}


    public Usuario(int id, String nombre, String apellidos, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.contrasena = contrasena;
    }

    // ── getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getContrasena() { return contrasena; }

    // ── setters
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    // ── metodo to string
    @Override
    public String toString() {
        return "Usuario{id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' + '}';
    }
}