package com.enlatados.services;

import com.enlatados.estructuras.ListaEnlazada;
import com.enlatados.models.Usuario;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

@Service
public class UsuarioService {

    private final ListaEnlazada<Usuario> usuarios = new ListaEnlazada<>();

    public void agregar(Usuario usuario) {
        if (buscarPorId(usuario.getId()) != null)
            throw new IllegalArgumentException("Ya existe un usuario con id: " + usuario.getId());
        usuarios.agregar(usuario);
    }

    public Usuario login(int id, String contrasena) {
        System.out.println("[LOGIN] Intento — id=" + id
                + ", contrasena='" + contrasena + "'"
                + ", usuarios en memoria: " + usuarios.getTamanio());

        for (Usuario u : usuarios.obtenerTodos()) {
            boolean idMatch   = (u.getId() == id);
            boolean passMatch = u.getContrasena().equals(contrasena);
            System.out.println("[LOGIN] Comparando con " + u
                    + " → id_match=" + idMatch + ", pass_match=" + passMatch);
        }

        Usuario usuario = buscarPorId(id);
        if (usuario == null) {
            System.out.println("[LOGIN] FALLO — no existe usuario con id=" + id);
            return null;
        }
        boolean passOk = usuario.getContrasena().equals(contrasena);
        System.out.println("[LOGIN] " + (passOk ? "OK — acceso concedido" : "FALLO — contraseña incorrecta"));
        return passOk ? usuario : null;
    }

    public Usuario buscarPorId(int id) {
        for (Usuario u : usuarios.obtenerTodos())
            if (u.getId() == id) return u;
        return null;
    }

    public List<Usuario> obtenerTodos() {
        return usuarios.obtenerTodos();
    }

    public int cargarDesdeCSV(MultipartFile archivo) {
        int count = 0;
        System.out.println("[CSV] Archivo recibido: " + archivo.getOriginalFilename()
                + ", tamaño: " + archivo.getSize() + " bytes");
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(archivo.getInputStream(), java.nio.charset.StandardCharsets.UTF_8))) {
            String linea;
            boolean primeraLinea = true;
            while ((linea = reader.readLine()) != null) {
                // Eliminar BOM UTF-8 si está presente en la primera línea
                if (primeraLinea && linea.startsWith("﻿")) {
                    linea = linea.substring(1);
                    System.out.println("[CSV] BOM UTF-8 detectado y eliminado");
                }
                if (primeraLinea) {
                    primeraLinea = false;
                    System.out.println("[CSV] Encabezado (omitido): " + linea);
                    continue;
                }
                System.out.println("[CSV] Procesando línea: " + linea);
                String[] campos = linea.split(";");
                System.out.println("[CSV] Campos encontrados: " + campos.length);
                if (campos.length < 4) {
                    System.out.println("[CSV] Línea ignorada (menos de 4 campos): " + linea);
                    continue;
                }
                try {
                    Usuario u = new Usuario(
                            Integer.parseInt(campos[0].trim()),
                            campos[1].trim(),
                            campos[2].trim(),
                            campos[3].trim()
                    );
                    agregar(u);
                    count++;
                    System.out.println("[CSV] Usuario cargado OK: id=" + u.getId());
                } catch (NumberFormatException e) {
                    System.out.println("[CSV] ERROR al parsear id en línea '" + linea + "': " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println("[CSV] Usuario duplicado en línea '" + linea + "': " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("[CSV] ERROR inesperado en línea '" + linea + "': " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("[CSV] ERROR al leer el archivo: " + e.getMessage());
            throw new RuntimeException("Error al procesar el archivo CSV: " + e.getMessage());
        }
        System.out.println("[CSV] Total usuarios cargados: " + count);
        return count;
    }
}
