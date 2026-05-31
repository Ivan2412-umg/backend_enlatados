package com.enlatados.services;

import com.enlatados.estructuras.Cola;
import com.enlatados.models.Repartidor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

@Service
public class RepartidorService {

    private final Cola<Repartidor> repartidores = new Cola<>();

    public void agregar(Repartidor repartidor) {
        repartidores.enqueue(repartidor);
    }

    public Repartidor modificar(long dpi, Repartidor actualizado) {
        Repartidor existente = buscarPorDpi(dpi);
        if (existente == null)
            throw new IllegalArgumentException("No existe un repartidor con DPI: " + dpi);
        existente.setNombre(actualizado.getNombre());
        existente.setApellidos(actualizado.getApellidos());
        existente.setTipoLicencia(actualizado.getTipoLicencia());
        existente.setNumeroTelefono(actualizado.getNumeroTelefono());
        return existente;
    }

    public void eliminar(long dpi) {
        List<Repartidor> todos = repartidores.obtenerTodos();
        boolean encontrado = false;
        for (Repartidor r : todos) if (r.getDpi() == dpi) { encontrado = true; break; }
        if (!encontrado)
            throw new IllegalArgumentException("No existe un repartidor con DPI: " + dpi);
        // vaciar y reconstruir la cola sin el repartidor eliminado
        while (!repartidores.estaVacia()) repartidores.dequeue();
        for (Repartidor r : todos) if (r.getDpi() != dpi) repartidores.enqueue(r);
    }

    // saca al primer repartidor disponible de la cola (FIFO)
    public Repartidor asignar() {
        if (repartidores.estaVacia())
            throw new IllegalStateException("No hay repartidores disponibles");
        return repartidores.dequeue();
    }

    // extrae un repartidor específico de la cola y reordena el resto
    public Repartidor asignarPorDpi(long dpi) {
        List<Repartidor> todos = repartidores.obtenerTodos();
        Repartidor objetivo = null;
        for (Repartidor r : todos) if (r.getDpi() == dpi) { objetivo = r; break; }
        if (objetivo == null)
            throw new IllegalArgumentException("Repartidor con DPI " + dpi + " no disponible");
        while (!repartidores.estaVacia()) repartidores.dequeue();
        for (Repartidor r : todos) if (r.getDpi() != dpi) repartidores.enqueue(r);
        return objetivo;
    }

    // regresa el repartidor al final de la cola al terminar su pedido
    public void devolver(Repartidor repartidor) {
        repartidores.enqueue(repartidor);
    }

    public Repartidor buscarPorDpi(long dpi) {
        for (Repartidor r : repartidores.obtenerTodos())
            if (r.getDpi() == dpi) return r;
        return null;
    }

    public List<Repartidor> obtenerTodos() {
        return repartidores.obtenerTodos();
    }

    public int cargarDesdeCSV(MultipartFile archivo) {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(archivo.getInputStream()))) {
            String linea;
            boolean primeraLinea = true;
            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) { primeraLinea = false; continue; }
                String[] campos = linea.split(",");
                if (campos.length < 5) continue;
                Repartidor r = new Repartidor(
                        Long.parseLong(campos[0].trim()),
                        campos[1].trim(),
                        campos[2].trim(),
                        campos[3].trim(),
                        campos[4].trim()
                );
                agregar(r);
                count++;
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al procesar el archivo CSV: " + e.getMessage());
        }
        return count;
    }
}
