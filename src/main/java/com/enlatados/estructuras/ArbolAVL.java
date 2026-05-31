package com.enlatados.estructuras;

import com.enlatados.models.Cliente;
import java.util.ArrayList;
import java.util.List;

public class ArbolAVL {

    private static class Nodo {
        long clave;
        Cliente valor; // cliente almacenado en este nodo
        Nodo izquierdo;
        Nodo derecho;
        int altura;

        Nodo(long clave, Cliente valor) {
            this.clave = clave;
            this.valor = valor;
            this.altura = 1;
        }
    }

    private Nodo raiz;

    public ArbolAVL() {
        raiz = null;
    }

    private int altura(Nodo nodo) {
        return nodo == null ? 0 : nodo.altura;
    }

    private int factorBalance(Nodo nodo) {
        return nodo == null ? 0 : altura(nodo.izquierdo) - altura(nodo.derecho);
    }

    private void actualizarAltura(Nodo nodo) {
        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
    }

    private Nodo rotarDerecha(Nodo y) {
        Nodo x = y.izquierdo;
        Nodo T2 = x.derecho;
        x.derecho = y;
        y.izquierdo = T2;
        actualizarAltura(y);
        actualizarAltura(x);
        return x;
    }

    private Nodo rotarIzquierda(Nodo x) {
        Nodo y = x.derecho;
        Nodo T2 = y.izquierdo;
        y.izquierdo = x;
        x.derecho = T2;
        actualizarAltura(x);
        actualizarAltura(y);
        return y;
    }

    private Nodo balancear(Nodo nodo) {
        actualizarAltura(nodo);
        int balance = factorBalance(nodo);

        if (balance > 1 && factorBalance(nodo.izquierdo) >= 0)
            return rotarDerecha(nodo);

        if (balance > 1 && factorBalance(nodo.izquierdo) < 0) {
            nodo.izquierdo = rotarIzquierda(nodo.izquierdo);
            return rotarDerecha(nodo);
        }

        if (balance < -1 && factorBalance(nodo.derecho) <= 0)
            return rotarIzquierda(nodo);

        if (balance < -1 && factorBalance(nodo.derecho) > 0) {
            nodo.derecho = rotarDerecha(nodo.derecho);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    private Nodo insertar(Nodo nodo, long clave, Cliente cliente) {
        if (nodo == null) return new Nodo(clave, cliente);

        if (clave < nodo.clave)
            nodo.izquierdo = insertar(nodo.izquierdo, clave, cliente);
        else if (clave > nodo.clave)
            nodo.derecho = insertar(nodo.derecho, clave, cliente);
        else {
            nodo.valor = cliente;
            return nodo;
        }

        return balancear(nodo);
    }

    private Nodo minimoNodo(Nodo nodo) {
        while (nodo.izquierdo != null) nodo = nodo.izquierdo;
        return nodo;
    }

    private Nodo eliminar(Nodo nodo, long clave) {
        if (nodo == null) return null;

        if (clave < nodo.clave)
            nodo.izquierdo = eliminar(nodo.izquierdo, clave);
        else if (clave > nodo.clave)
            nodo.derecho = eliminar(nodo.derecho, clave);
        else {
            if (nodo.izquierdo == null) return nodo.derecho;
            if (nodo.derecho == null) return nodo.izquierdo;
            Nodo sucesor = minimoNodo(nodo.derecho);
            nodo.clave = sucesor.clave;
            nodo.valor = sucesor.valor;
            nodo.derecho = eliminar(nodo.derecho, sucesor.clave);
        }

        return balancear(nodo);
    }

    private Cliente buscar(Nodo nodo, long clave) {
        if (nodo == null) return null;
        if (clave == nodo.clave) return nodo.valor;
        if (clave < nodo.clave) return buscar(nodo.izquierdo, clave);
        return buscar(nodo.derecho, clave);
    }

    private void inOrden(Nodo nodo, List<Cliente> lista) {
        if (nodo == null) return;
        inOrden(nodo.izquierdo, lista);
        lista.add(nodo.valor);
        inOrden(nodo.derecho, lista);
    }

    public void insertar(Cliente cliente) {
        raiz = insertar(raiz, cliente.getDpi(), cliente);
    }

    public void eliminar(long dpi) {
        raiz = eliminar(raiz, dpi);
    }

    public Cliente buscar(long dpi) {
        return buscar(raiz, dpi);
    }

    public List<Cliente> obtenerTodos() {
        List<Cliente> lista = new ArrayList<>();
        inOrden(raiz, lista);
        return lista;
    }
}
