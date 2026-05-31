package com.enlatados.services;

import com.enlatados.estructuras.ListaEnlazada;
import com.enlatados.models.Pedido;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final ListaEnlazada<Pedido> pedidos = new ListaEnlazada<>();
    private int contadorPedidos = 0;

    public Pedido crearPedido(Pedido pedido) {
        System.out.println(">>> [PedidoService] crearPedido() - iniciando...");
        pedido.setNumeroPedido(++contadorPedidos);
        System.out.println(">>> numeroPedido asignado: " + pedido.getNumeroPedido());
        pedido.setFechaHoraInicio(LocalDateTime.now());
        System.out.println(">>> fechaHoraInicio: " + pedido.getFechaHoraInicio());
        pedido.setEstado("PENDIENTE");
        System.out.println(">>> estado: " + pedido.getEstado());
        pedidos.agregar(pedido);
        System.out.println(">>> Pedido guardado en ListaEnlazada. Total pedidos: " + pedidos.obtenerTodos().size());
        return pedido;
    }

    public Pedido completarPedido(int numeroPedido) {
        Pedido pedido = buscarPorNumero(numeroPedido);
        if (pedido == null)
            throw new IllegalArgumentException("No existe un pedido con número: " + numeroPedido);
        if ("COMPLETADO".equals(pedido.getEstado()))
            throw new IllegalStateException("El pedido " + numeroPedido + " ya está completado");
        pedido.setEstado("COMPLETADO");
        return pedido;
    }

    public Pedido buscarPorNumero(int numeroPedido) {
        for (Pedido p : pedidos.obtenerTodos())
            if (p.getNumeroPedido() == numeroPedido) return p;
        return null;
    }

    public List<Pedido> obtenerTodos() {
        return pedidos.obtenerTodos();
    }
}
