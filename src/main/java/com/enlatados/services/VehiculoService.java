package com.enlatados.services;

import com.enlatados.estructuras.Cola;
import com.enlatados.models.Vehiculo;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

@Service
public class VehiculoService {

    private final Cola<Vehiculo> vehiculos = new Cola<>();

    public void agregar(Vehiculo vehiculo) {
        vehiculos.enqueue(vehiculo);
    }

    public Vehiculo modificar(String placa, Vehiculo actualizado) {
        Vehiculo existente = buscarPorPlaca(placa);
        if (existente == null)
            throw new IllegalArgumentException("No existe un vehículo con placa: " + placa);
        existente.setMarca(actualizado.getMarca());
        existente.setModelo(actualizado.getModelo());
        existente.setColor(actualizado.getColor());
        existente.setAnio(actualizado.getAnio());
        existente.setTipoTransmision(actualizado.getTipoTransmision());
        return existente;
    }

    public void eliminar(String placa) {
        List<Vehiculo> todos = vehiculos.obtenerTodos();
        boolean encontrado = false;
        for (Vehiculo v : todos) if (v.getPlaca().equalsIgnoreCase(placa)) { encontrado = true; break; }
        if (!encontrado)
            throw new IllegalArgumentException("No existe un vehículo con placa: " + placa);
        // vaciar y reconstruir la cola sin el vehículo eliminado
        while (!vehiculos.estaVacia()) vehiculos.dequeue();
        for (Vehiculo v : todos) if (!v.getPlaca().equalsIgnoreCase(placa)) vehiculos.enqueue(v);
    }

    // saca el primer vehículo disponible de la cola (FIFO)
    public Vehiculo asignar() {
        if (vehiculos.estaVacia())
            throw new IllegalStateException("No hay vehículos disponibles");
        return vehiculos.dequeue();
    }

    // extrae un vehículo específico de la cola y reordena el resto
    public Vehiculo asignarPorPlaca(String placa) {
        List<Vehiculo> todos = vehiculos.obtenerTodos();
        Vehiculo objetivo = null;
        for (Vehiculo v : todos) if (v.getPlaca().equalsIgnoreCase(placa)) { objetivo = v; break; }
        if (objetivo == null)
            throw new IllegalArgumentException("Vehículo con placa " + placa + " no disponible");
        while (!vehiculos.estaVacia()) vehiculos.dequeue();
        for (Vehiculo v : todos) if (!v.getPlaca().equalsIgnoreCase(placa)) vehiculos.enqueue(v);
        return objetivo;
    }

    // regresa el vehículo al final de la cola al liberarse
    public void devolver(Vehiculo vehiculo) {
        vehiculos.enqueue(vehiculo);
    }

    public Vehiculo buscarPorPlaca(String placa) {
        for (Vehiculo v : vehiculos.obtenerTodos())
            if (v.getPlaca().equalsIgnoreCase(placa)) return v;
        return null;
    }

    public List<Vehiculo> obtenerTodos() {
        return vehiculos.obtenerTodos();
    }

    public int cargarDesdeCSV(MultipartFile archivo) {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(archivo.getInputStream()))) {
            String linea;
            boolean primeraLinea = true;
            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) { primeraLinea = false; continue; }
                String[] campos = linea.split(",");
                if (campos.length < 6) continue;
                Vehiculo v = new Vehiculo(
                        campos[0].trim(),
                        campos[1].trim(),
                        campos[2].trim(),
                        campos[3].trim(),
                        Integer.parseInt(campos[4].trim()),
                        campos[5].trim()
                );
                agregar(v);
                count++;
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al procesar el archivo CSV: " + e.getMessage());
        }
        return count;
    }
}
