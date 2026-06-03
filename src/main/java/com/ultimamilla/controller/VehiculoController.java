package com.ultimamilla.controller;

import com.ultimamilla.dto.VehiculoDTO;
import com.ultimamilla.enums.TipoVehiculo;
import com.ultimamilla.service.VehiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
@Tag(name = "Vehículos", description = "Gestión de vehículos de reparto")
public class VehiculoController {

    private final VehiculoService vehiculoService;

    @org.springframework.beans.factory.annotation.Autowired
    public VehiculoController(VehiculoService vehiculoService) {
        this.vehiculoService = vehiculoService;
    }

    @GetMapping
    @Operation(summary = "Listar todos los vehículos")
    public ResponseEntity<List<VehiculoDTO>> findAll() {
        return ResponseEntity.ok(vehiculoService.findAll());
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Listar vehículos disponibles")
    public ResponseEntity<List<VehiculoDTO>> findDisponibles() {
        return ResponseEntity.ok(vehiculoService.findDisponibles());
    }

    @GetMapping("/tipo/{tipo}")
    @Operation(summary = "Listar vehículos por tipo")
    public ResponseEntity<List<VehiculoDTO>> findByTipo(@PathVariable TipoVehiculo tipo) {
        return ResponseEntity.ok(vehiculoService.findByTipo(tipo));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener vehículo por ID")
    public ResponseEntity<VehiculoDTO> findById(@PathVariable String id) {
        return ResponseEntity.ok(vehiculoService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Registrar nuevo vehículo")
    public ResponseEntity<VehiculoDTO> save(@Valid @RequestBody VehiculoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculoService.save(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar vehículo")
    public ResponseEntity<VehiculoDTO> update(@PathVariable String id, @Valid @RequestBody VehiculoDTO dto) {
        return ResponseEntity.ok(vehiculoService.update(id, dto));
    }

    @PatchMapping("/{id}/disponibilidad")
    @Operation(summary = "Cambiar disponibilidad del vehículo")
    public ResponseEntity<VehiculoDTO> cambiarDisponibilidad(
            @PathVariable String id,
            @RequestParam boolean disponible) {
        return ResponseEntity.ok(vehiculoService.cambiarDisponibilidad(id, disponible));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar vehículo")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        vehiculoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
