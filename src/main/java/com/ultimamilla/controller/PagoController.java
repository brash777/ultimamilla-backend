package com.ultimamilla.controller;

import com.ultimamilla.dto.PagoDTO;
import com.ultimamilla.enums.EstadoPago;
import com.ultimamilla.service.PagoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pagos")
@Tag(name = "Pagos", description = "Gestión y validación de pagos (Sistema de Pagos externo)")
public class PagoController {

    private final PagoService pagoService;

    @org.springframework.beans.factory.annotation.Autowired
    public PagoController(PagoService pagoService) {
        this.pagoService = pagoService;
    }

    @PostMapping
    @Operation(summary = "Crear pago para un pedido")
    public ResponseEntity<PagoDTO> crearPago(@Valid @RequestBody PagoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pagoService.crearPago(dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener pago por ID")
    public ResponseEntity<PagoDTO> findById(@PathVariable String id) {
        return ResponseEntity.ok(pagoService.findById(id));
    }

    @GetMapping("/pedido/{pedidoId}")
    @Operation(summary = "Obtener pago por ID de pedido")
    public ResponseEntity<PagoDTO> findByPedido(@PathVariable String pedidoId) {
        return ResponseEntity.ok(pagoService.findByPedido(pedidoId));
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Listar pagos por estado")
    public ResponseEntity<List<PagoDTO>> findByEstado(@PathVariable EstadoPago estado) {
        return ResponseEntity.ok(pagoService.findByEstado(estado));
    }

    @PatchMapping("/{id}/validar")
    @Operation(summary = "Validar pago contra sistema externo de pagos")
    public ResponseEntity<PagoDTO> validarPago(
            @PathVariable String id,
            @RequestParam String referenciaPago) {
        return ResponseEntity.ok(pagoService.validarPago(id, referenciaPago));
    }

    @PatchMapping("/{id}/estado/{estado}")
    @Operation(summary = "Actualizar estado del pago")
    public ResponseEntity<PagoDTO> actualizarEstado(
            @PathVariable String id,
            @PathVariable EstadoPago estado) {
        return ResponseEntity.ok(pagoService.actualizarEstado(id, estado));
    }
}
