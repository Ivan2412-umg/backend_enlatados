package com.enlatados.services;

import com.enlatados.estructuras.ArbolAVL;
import com.enlatados.models.Cliente;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

@Service
public class ClienteService {

    private final ArbolAVL clientes = new ArbolAVL();

    public void agregar(Cliente cliente) {
        if (clientes.buscar(cliente.getDpi()) != null)
            throw new IllegalArgumentException("Ya existe un cliente con DPI: " + cliente.getDpi());
        clientes.insertar(cliente);
    }

    public Cliente modificar(long dpi, Cliente actualizado) {
        if (clientes.buscar(dpi) == null)
            throw new IllegalArgumentException("No existe un cliente con DPI: " + dpi);
        // se elimina y se reinserta para mantener la integridad del árbol
        clientes.eliminar(dpi);
        actualizado.setDpi(dpi);
        clientes.insertar(actualizado);
        return actualizado;
    }

    public void eliminar(long dpi) {
        if (clientes.buscar(dpi) == null)
            throw new IllegalArgumentException("No existe un cliente con DPI: " + dpi);
        clientes.eliminar(dpi);
    }

    public Cliente buscarPorDpi(long dpi) {
        return clientes.buscar(dpi);
    }

    public List<Cliente> obtenerTodos() {
        return clientes.obtenerTodos();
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
                Cliente c = new Cliente(
                        Long.parseLong(campos[0].trim()),
                        campos[1].trim(),
                        campos[2].trim(),
                        campos[3].trim(),
                        campos[4].trim()
                );
                agregar(c);
                count++;
            }
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error al procesar el archivo CSV: " + e.getMessage());
        }
        return count;
    }
}
