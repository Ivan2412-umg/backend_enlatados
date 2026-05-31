package com.enlatados.controllers;

import com.enlatados.services.AlmacenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/almacen")
@CrossOrigin(origins = "*")
public class AlmacenController {

    @Autowired
    private AlmacenService almacenService;

    @PostMapping("/agregar")
    public ResponseEntity<?> agregar(@RequestBody Map<String, Object> body) {
        try {
            int cantidad = ((Number) body.get("cantidad")).intValue();
            almacenService.push(cantidad);
            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("mensaje", "Se agregaron " + cantidad + " caja(s) al almacén");
            respuesta.put("totalDisponible", almacenService.getTotalCajas());
            return ResponseEntity.ok(respuesta);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    @GetMapping("/cajas")
    public ResponseEntity<?> getCajas() {
        return ResponseEntity.ok(almacenService.getCajas());
    }

    @GetMapping("/total")
    public ResponseEntity<?> getTotal() {
        Map<String, Integer> respuesta = new HashMap<>();
        respuesta.put("total", almacenService.getTotalCajas());
        return ResponseEntity.ok(respuesta);
    }
}
