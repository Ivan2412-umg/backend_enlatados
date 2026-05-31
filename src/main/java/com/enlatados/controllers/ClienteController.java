package com.enlatados.controllers;

import com.enlatados.models.Cliente;
import com.enlatados.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ResponseEntity<?> agregar(@RequestBody Cliente cliente) {
        try {
            clienteService.agregar(cliente);
            return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    @PutMapping("/{dpi}")
    public ResponseEntity<?> modificar(@PathVariable long dpi, @RequestBody Cliente cliente) {
        try {
            Cliente modificado = clienteService.modificar(dpi, cliente);
            return ResponseEntity.ok(modificado);
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    @DeleteMapping("/{dpi}")
    public ResponseEntity<?> eliminar(@PathVariable long dpi) {
        try {
            clienteService.eliminar(dpi);
            Map<String, String> response = new HashMap<>();
            response.put("mensaje", "Cliente con DPI " + dpi + " eliminado correctamente");
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    @GetMapping("/{dpi}")
    public ResponseEntity<?> buscar(@PathVariable long dpi) {
        try {
            Cliente cliente = clienteService.buscarPorDpi(dpi);
            if (cliente == null) {
                Map<String, String> error = new HashMap<>();
                error.put("mensaje", "Cliente no encontrado con DPI: " + dpi);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(cliente);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        return ResponseEntity.ok(clienteService.obtenerTodos());
    }

    @PostMapping("/cargar")
    public ResponseEntity<?> cargarCSV(@RequestParam("archivo") MultipartFile archivo) {
        try {
            int cantidad = clienteService.cargarDesdeCSV(archivo);
            Map<String, String> response = new HashMap<>();
            response.put("mensaje", "Se cargaron " + cantidad + " clientes correctamente");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}
