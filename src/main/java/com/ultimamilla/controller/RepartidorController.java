package com.ultimamilla.controller;

import com.ultimamilla.dto.RepartidorDTO;
import com.ultimamilla.service.RepartidorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/repartidores")
@Tag(name = "Repartidores", description = "Gestión de repartidores")
public class RepartidorController {

    private final RepartidorService repartidorService;

    @org.springframework.beans.factory.annotation.Autowired
    public RepartidorController(RepartidorService repartidorService) {
        this.repartidorService = repartidorService;
    }

    @GetMapping
    @Operation(summary = "Listar todos los repartidores")
    public ResponseEntity<List<RepartidorDTO>> findAll() {
        return ResponseEntity.ok(repartidorService.findAll());
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Listar repartidores disponibles")
    public ResponseEntity<List<RepartidorDTO>> findDisponibles() {
        return ResponseEntity.ok(repartidorService.findDisponibles());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener repartidor por ID")
    public ResponseEntity<RepartidorDTO> findById(@PathVariable String id) {
        return ResponseEntity.ok(repartidorService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Crear nuevo repartidor")
    public ResponseEntity<RepartidorDTO> save(@Valid @RequestBody RepartidorDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repartidorService.save(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar repartidor")
    public ResponseEntity<RepartidorDTO> update(@PathVariable String id, @Valid @RequestBody RepartidorDTO dto) {
        return ResponseEntity.ok(repartidorService.update(id, dto));
    }

    @PatchMapping("/{id}/zona/{zonaId}")
    @Operation(summary = "Asignar zona a repartidor")
    public ResponseEntity<RepartidorDTO> asignarZona(@PathVariable String id, @PathVariable String zonaId) {
        return ResponseEntity.ok(repartidorService.asignarZona(id, zonaId));
    }

    @PatchMapping("/{id}/disponibilidad")
    @Operation(summary = "Cambiar disponibilidad del repartidor")
    public ResponseEntity<RepartidorDTO> cambiarDisponibilidad(
            @PathVariable String id,
            @RequestParam boolean disponible) {
        return ResponseEntity.ok(repartidorService.cambiarDisponibilidad(id, disponible));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar repartidor")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        repartidorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
