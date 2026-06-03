package com.ultimamilla.controller;

import com.ultimamilla.dto.ZonaDTO;
import com.ultimamilla.service.ZonaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zonas")
@Tag(name = "Zonas", description = "Gestión de zonas geográficas de reparto")
public class ZonaController {

    private final ZonaService zonaService;

    @org.springframework.beans.factory.annotation.Autowired
    public ZonaController(ZonaService zonaService) {
        this.zonaService = zonaService;
    }

    @GetMapping
    @Operation(summary = "Listar todas las zonas")
    public ResponseEntity<List<ZonaDTO>> findAll() {
        return ResponseEntity.ok(zonaService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener zona por ID")
    public ResponseEntity<ZonaDTO> findById(@PathVariable String id) {
        return ResponseEntity.ok(zonaService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Crear nueva zona")
    public ResponseEntity<ZonaDTO> save(@Valid @RequestBody ZonaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(zonaService.save(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar zona")
    public ResponseEntity<ZonaDTO> update(@PathVariable String id, @Valid @RequestBody ZonaDTO dto) {
        return ResponseEntity.ok(zonaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar zona")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        zonaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
