package com.enlatados.models;

import java.time.LocalDateTime;
import java.util.List;

public class Pedido {

    private int numeroPedido;
    private String departamentoOrigen;
    private String departamentoDestino;
    private LocalDateTime fechaHoraInicio;
    private Cliente cliente;        // cliente que realiza el pedido
    private Repartidor repartidor;  // repartidor asignado al pedido
    private Vehiculo vehiculo;      // vehículo asignado al pedido
    private List<Caja> cajasProducto; // cajas que contiene el pedido
    private int numeroCajas;
    private String estado;

    public Pedido() {}

    public Pedido(int numeroPedido, String departamentoOrigen, String departamentoDestino,
                  LocalDateTime fechaHoraInicio, Cliente cliente, Repartidor repartidor,
                  Vehiculo vehiculo, List<Caja> cajasProducto, int numeroCajas, String estado) {
        this.numeroPedido = numeroPedido;
        this.departamentoOrigen = departamentoOrigen;
        this.departamentoDestino = departamentoDestino;
        this.fechaHoraInicio = fechaHoraInicio;
        this.cliente = cliente;
        this.repartidor = repartidor;
        this.vehiculo = vehiculo;
        this.cajasProducto = cajasProducto;
        this.numeroCajas = numeroCajas;
        this.estado = estado;
    }

    public int getNumeroPedido() { return numeroPedido; }
    public String getDepartamentoOrigen() { return departamentoOrigen; }
    public String getDepartamentoDestino() { return departamentoDestino; }
    public LocalDateTime getFechaHoraInicio() { return fechaHoraInicio; }
    public Cliente getCliente() { return cliente; }
    public Repartidor getRepartidor() { return repartidor; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public List<Caja> getCajasProducto() { return cajasProducto; }
    public int getNumeroCajas() { return numeroCajas; }
    public String getEstado() { return estado; }

    public void setNumeroPedido(int numeroPedido) { this.numeroPedido = numeroPedido; }
    public void setDepartamentoOrigen(String departamentoOrigen) { this.departamentoOrigen = departamentoOrigen; }
    public void setDepartamentoDestino(String departamentoDestino) { this.departamentoDestino = departamentoDestino; }
    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) { this.fechaHoraInicio = fechaHoraInicio; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public void setRepartidor(Repartidor repartidor) { this.repartidor = repartidor; }
    public void setVehiculo(Vehiculo vehiculo) { this.vehiculo = vehiculo; }
    public void setCajasProducto(List<Caja> cajasProducto) { this.cajasProducto = cajasProducto; }
    public void setNumeroCajas(int numeroCajas) { this.numeroCajas = numeroCajas; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Pedido{numeroPedido=" + numeroPedido +
                ", departamentoOrigen='" + departamentoOrigen + '\'' +
                ", departamentoDestino='" + departamentoDestino + '\'' +
                ", fechaHoraInicio=" + fechaHoraInicio +
                ", cliente=" + cliente +
                ", repartidor=" + repartidor +
                ", vehiculo=" + vehiculo +
                ", cajasProducto=" + cajasProducto +
                ", numeroCajas=" + numeroCajas +
                ", estado='" + estado + '\'' + '}';
    }
}
