package com.enlatados.controllers;

import com.enlatados.models.Repartidor;
import com.enlatados.services.RepartidorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/repartidores")
@CrossOrigin(origins = "*")
public class RepartidorController {

    @Autowired
    private RepartidorService repartidorService;

    @PostMapping
    public ResponseEntity<?> agregar(@RequestBody Repartidor repartidor) {
        try {
            repartidorService.agregar(repartidor);
            return ResponseEntity.status(HttpStatus.CREATED).body(repartidor);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{dpi}")
    public ResponseEntity<?> modificar(@PathVariable long dpi, @RequestBody Repartidor repartidor) {
        try {
            Repartidor modificado = repartidorService.modificar(dpi, repartidor);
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
            repartidorService.eliminar(dpi);
            Map<String, String> response = new HashMap<>();
            response.put("mensaje", "Repartidor con DPI " + dpi + " eliminado correctamente");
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
            Repartidor repartidor = repartidorService.buscarPorDpi(dpi);
            if (repartidor == null) {
                Map<String, String> error = new HashMap<>();
                error.put("mensaje", "Repartidor no encontrado con DPI: " + dpi);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(repartidor);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        return ResponseEntity.ok(repartidorService.obtenerTodos());
    }

    @PostMapping("/cargar")
    public ResponseEntity<?> cargarCSV(@RequestParam("archivo") MultipartFile archivo) {
        try {
            int cantidad = repartidorService.cargarDesdeCSV(archivo);
            Map<String, String> response = new HashMap<>();
            response.put("mensaje", "Se cargaron " + cantidad + " repartidores correctamente");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}
