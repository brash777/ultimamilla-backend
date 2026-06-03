package com.ultimamilla.controller;

import com.ultimamilla.dto.PedidoDTO;
import com.ultimamilla.enums.EstadoPedido;
import com.ultimamilla.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@Tag(name = "Pedidos", description = "Gestión de pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    @org.springframework.beans.factory.annotation.Autowired
    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    @Operation(summary = "Listar todos los pedidos")
    public ResponseEntity<List<PedidoDTO>> findAll() {
        return ResponseEntity.ok(pedidoService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener pedido por ID")
    public ResponseEntity<PedidoDTO> findById(@PathVariable String id) {
        return ResponseEntity.ok(pedidoService.findById(id));
    }

    @GetMapping("/cliente/{clienteId}")
    @Operation(summary = "Listar pedidos por cliente")
    public ResponseEntity<List<PedidoDTO>> findByCliente(@PathVariable String clienteId) {
        return ResponseEntity.ok(pedidoService.findByCliente(clienteId));
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Listar pedidos por estado")
    public ResponseEntity<List<PedidoDTO>> findByEstado(@PathVariable EstadoPedido estado) {
        return ResponseEntity.ok(pedidoService.findByEstado(estado));
    }

    @GetMapping("/sin-ruta")
    @Operation(summary = "Listar pedidos confirmados sin ruta asignada")
    public ResponseEntity<List<PedidoDTO>> findSinRuta() {
        return ResponseEntity.ok(pedidoService.findSinRuta());
    }

    @PostMapping
    @Operation(summary = "Crear nuevo pedido")
    public ResponseEntity<PedidoDTO> save(@Valid @RequestBody PedidoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.save(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar pedido")
    public ResponseEntity<PedidoDTO> update(@PathVariable String id, @RequestBody PedidoDTO dto) {
        return ResponseEntity.ok(pedidoService.update(id, dto));
    }

    @PatchMapping("/{id}/estado/{estado}")
    @Operation(summary = "Cambiar estado del pedido")
    public ResponseEntity<PedidoDTO> cambiarEstado(
            @PathVariable String id,
            @PathVariable EstadoPedido estado) {
        return ResponseEntity.ok(pedidoService.cambiarEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar pedido")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        pedidoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
