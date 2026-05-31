package com.enlatados.services;

import com.enlatados.estructuras.Pila;
import com.enlatados.models.Caja;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AlmacenService {

    private final Pila<Caja> pila = new Pila<>();
    private int contadorCorrelativos = 0;

    public void push(int cantidad) {
        for (int i = 0; i < cantidad; i++)
            pila.push(new Caja(++contadorCorrelativos, LocalDate.now()));
    }

    public List<Caja> pop(int cantidad) {
        if (pila.getTamanio() < cantidad)
            throw new IllegalStateException(
                    "No hay suficientes cajas en el almacén. Disponibles: "
                    + pila.getTamanio() + ", Requeridas: " + cantidad);
        List<Caja> cajas = new ArrayList<>();
        for (int i = 0; i < cantidad; i++)
            cajas.add(pila.pop());
        return cajas;
    }

    public List<Caja> getCajas() {
        return pila.obtenerTodos();
    }

    public int getTotalCajas() {
        return pila.getTamanio();
    }
}
