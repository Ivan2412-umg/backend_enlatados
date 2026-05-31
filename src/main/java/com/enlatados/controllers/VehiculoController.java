package com.enlatados.controllers;

import com.enlatados.models.Vehiculo;
import com.enlatados.services.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/vehiculos")
@CrossOrigin(origins = "*")
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    @PostMapping
    public ResponseEntity<?> agregar(@RequestBody Vehiculo vehiculo) {
        try {
            vehiculoService.agregar(vehiculo);
            return ResponseEntity.status(HttpStatus.CREATED).body(vehiculo);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PutMapping("/{placa}")
    public ResponseEntity<?> modificar(@PathVariable String placa, @RequestBody Vehiculo vehiculo) {
        try {
            Vehiculo modificado = vehiculoService.modificar(placa, vehiculo);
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

    @DeleteMapping("/{placa}")
    public ResponseEntity<?> eliminar(@PathVariable String placa) {
        try {
            vehiculoService.eliminar(placa);
            Map<String, String> response = new HashMap<>();
            response.put("mensaje", "Vehículo con placa " + placa + " eliminado correctamente");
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

    @GetMapping("/{placa}")
    public ResponseEntity<?> buscar(@PathVariable String placa) {
        try {
            Vehiculo vehiculo = vehiculoService.buscarPorPlaca(placa);
            if (vehiculo == null) {
                Map<String, String> error = new HashMap<>();
                error.put("mensaje", "Vehículo no encontrado con placa: " + placa);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(vehiculo);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        return ResponseEntity.ok(vehiculoService.obtenerTodos());
    }

    @PostMapping("/cargar")
    public ResponseEntity<?> cargarCSV(@RequestParam("archivo") MultipartFile archivo) {
        try {
            int cantidad = vehiculoService.cargarDesdeCSV(archivo);
            Map<String, String> response = new HashMap<>();
            response.put("mensaje", "Se cargaron " + cantidad + " vehículos correctamente");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}
