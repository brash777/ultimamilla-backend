package com.ultimamilla.controller;

import com.ultimamilla.dto.ParadaDTO;
import com.ultimamilla.dto.RutaDTO;
import com.ultimamilla.dto.RutaOptimizadaDTO;
import com.ultimamilla.enums.EstadoRuta;
import com.ultimamilla.service.GoogleMapsService;
import com.ultimamilla.service.RutaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rutas")
@Tag(name = "Rutas", description = "Gestión de rutas de reparto")
public class RutaController {

    private final RutaService rutaService;
    private final GoogleMapsService googleMapsService;

    @org.springframework.beans.factory.annotation.Autowired
    public RutaController(RutaService rutaService, GoogleMapsService googleMapsService) {
        this.rutaService = rutaService;
        this.googleMapsService = googleMapsService;
    }

    @GetMapping
    @Operation(summary = "Listar todas las rutas")
    public ResponseEntity<List<RutaDTO>> findAll() {
        return ResponseEntity.ok(rutaService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener ruta por ID")
    public ResponseEntity<RutaDTO> findById(@PathVariable String id) {
        return ResponseEntity.ok(rutaService.findById(id));
    }

    @GetMapping("/repartidor/{repartidorId}")
    @Operation(summary = "Listar rutas por repartidor")
    public ResponseEntity<List<RutaDTO>> findByRepartidor(@PathVariable String repartidorId) {
        return ResponseEntity.ok(rutaService.findByRepartidor(repartidorId));
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Listar rutas por estado")
    public ResponseEntity<List<RutaDTO>> findByEstado(@PathVariable EstadoRuta estado) {
        return ResponseEntity.ok(rutaService.findByEstado(estado));
    }

    @PostMapping
    @Operation(summary = "Crear nueva ruta")
    public ResponseEntity<RutaDTO> save(@Valid @RequestBody RutaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(rutaService.save(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar ruta")
    public ResponseEntity<RutaDTO> update(@PathVariable String id, @RequestBody RutaDTO dto) {
        return ResponseEntity.ok(rutaService.update(id, dto));
    }

    @PatchMapping("/{id}/estado/{estado}")
    @Operation(summary = "Cambiar estado de la ruta")
    public ResponseEntity<RutaDTO> cambiarEstado(
            @PathVariable String id,
            @PathVariable EstadoRuta estado) {
        return ResponseEntity.ok(rutaService.cambiarEstado(id, estado));
    }

    @PatchMapping("/{id}/asignar")
    @Operation(summary = "Asignar repartidor y vehículo a la ruta")
    public ResponseEntity<RutaDTO> asignarRepartidorYVehiculo(
            @PathVariable String id,
            @RequestParam String repartidorId,
            @RequestParam String vehiculoId) {
        return ResponseEntity.ok(rutaService.asignarRepartidorYVehiculo(id, repartidorId, vehiculoId));
    }

    @PostMapping("/{id}/paradas")
    @Operation(summary = "Agregar parada a la ruta")
    public ResponseEntity<RutaDTO> agregarParada(
            @PathVariable String id,
            @Valid @RequestBody ParadaDTO paradaDTO) {
        return ResponseEntity.ok(rutaService.agregarParada(id, paradaDTO));
    }

    @PatchMapping("/{id}/paradas/{ordenVisita}/estado")
    @Operation(summary = "Actualizar estado de entrega de una parada")
    public ResponseEntity<RutaDTO> actualizarEstadoParada(
            @PathVariable String id,
            @PathVariable int ordenVisita,
            @RequestParam String estadoEntrega) {
        return ResponseEntity.ok(rutaService.actualizarEstadoParada(id, ordenVisita, estadoEntrega));
    }

    @GetMapping("/maps/calcular")
    @Operation(summary = "Calcular ruta entre dos direcciones usando Google Maps")
    public ResponseEntity<RutaOptimizadaDTO> calcularRuta(
            @RequestParam String origen,
            @RequestParam String destino) {
        return ResponseEntity.ok(googleMapsService.calcularRuta(origen, destino));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar ruta")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        rutaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
