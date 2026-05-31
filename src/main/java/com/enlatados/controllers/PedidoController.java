package com.enlatados.controllers;

import com.enlatados.models.Caja;
import com.enlatados.models.Cliente;
import com.enlatados.models.Pedido;
import com.enlatados.models.Repartidor;
import com.enlatados.models.Vehiculo;
import com.enlatados.services.AlmacenService;
import com.enlatados.services.ClienteService;
import com.enlatados.services.PedidoService;
import com.enlatados.services.RepartidorService;
import com.enlatados.services.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;
    @Autowired
    private AlmacenService almacenService;
    @Autowired
    private ClienteService clienteService;
    @Autowired
    private RepartidorService repartidorService;
    @Autowired
    private VehiculoService vehiculoService;

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Map<String, Object> body) {
        try {
            System.out.println(">>> [PedidoController] crear() - body recibido: " + body);

            String depOrigen = (String) body.get("departamentoOrigen");
            String depDestino = (String) body.get("departamentoDestino");
            int numeroCajas = ((Number) body.get("numeroCajas")).intValue();
            long dpiCliente = ((Number) body.get("clienteId")).longValue();
            long dpiRepartidor = ((Number) body.get("repartidorId")).longValue();
            String placaVehiculo = (String) body.get("vehiculoPlaca");

            System.out.println(">>> depOrigen=" + depOrigen + ", depDestino=" + depDestino
                    + ", numeroCajas=" + numeroCajas + ", dpiCliente=" + dpiCliente
                    + ", dpiRepartidor=" + dpiRepartidor + ", placaVehiculo=" + placaVehiculo);

            System.out.println(">>> Buscando cliente en árbol AVL con DPI: " + dpiCliente);
            Cliente cliente = clienteService.buscarPorDpi(dpiCliente);
            if (cliente == null) {
                System.out.println(">>> Cliente NO encontrado con DPI: " + dpiCliente);
                Map<String, String> error = new HashMap<>();
                error.put("mensaje", "Cliente no encontrado con DPI: " + dpiCliente);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            System.out.println(">>> Cliente encontrado: " + cliente);

            System.out.println(">>> Buscando repartidor en cola con DPI: " + dpiRepartidor);
            // extrae de la cola al repartidor y vehículo solicitados
            Repartidor repartidor = repartidorService.asignarPorDpi(dpiRepartidor);
            System.out.println(">>> Repartidor asignado: " + repartidor);

            System.out.println(">>> Buscando vehículo en cola con placa: " + placaVehiculo);
            Vehiculo vehiculo = vehiculoService.asignarPorPlaca(placaVehiculo);
            System.out.println(">>> Vehículo asignado: " + vehiculo);

            System.out.println(">>> Verificando almacén: disponibles=" + almacenService.getTotalCajas() + ", requeridas=" + numeroCajas);
            if (almacenService.getTotalCajas() < numeroCajas) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "No hay suficientes cajas en el almacén. Disponibles: "
                        + almacenService.getTotalCajas() + ", Requeridas: " + numeroCajas);
                return ResponseEntity.badRequest().body(error);
            }
            List<Caja> cajas = almacenService.pop(numeroCajas);
            System.out.println(">>> Cajas sacadas del almacén: " + cajas);

            Pedido pedido = new Pedido();
            pedido.setDepartamentoOrigen(depOrigen);
            pedido.setDepartamentoDestino(depDestino);
            pedido.setCliente(cliente);
            pedido.setRepartidor(repartidor);
            pedido.setVehiculo(vehiculo);
            pedido.setCajasProducto(cajas);
            pedido.setNumeroCajas(numeroCajas);
            System.out.println(">>> Pedido armado, enviando a PedidoService...");

            Pedido creado = pedidoService.crearPedido(pedido);
            System.out.println(">>> Pedido creado con número: " + creado.getNumeroPedido());
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);

        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    @PutMapping("/{numeroPedido}/completar")
    public ResponseEntity<?> completar(@PathVariable int numeroPedido) {
        try {
            Pedido pedido = pedidoService.completarPedido(numeroPedido);
            // devolver repartidor y vehículo a sus respectivas colas
            repartidorService.devolver(pedido.getRepartidor());
            vehiculoService.devolver(pedido.getVehiculo());
            return ResponseEntity.ok(pedido);
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        } catch (IllegalStateException e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    @GetMapping("/{numeroPedido}")
    public ResponseEntity<?> buscar(@PathVariable int numeroPedido) {
        try {
            Pedido pedido = pedidoService.buscarPorNumero(numeroPedido);
            if (pedido == null) {
                Map<String, String> error = new HashMap<>();
                error.put("mensaje", "Pedido no encontrado con número: " + numeroPedido);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
            }
            return ResponseEntity.ok(pedido);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("mensaje", e.getMessage());
            return ResponseEntity.internalServerError().body(error);
        }
    }

    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        return ResponseEntity.ok(pedidoService.obtenerTodos());
    }
}
