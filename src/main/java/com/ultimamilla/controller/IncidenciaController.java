package com.ultimamilla.controller;

import com.ultimamilla.dto.IncidenciaDTO;
import com.ultimamilla.enums.TipoIncidencia;
import com.ultimamilla.service.IncidenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidencias")
@Tag(name = "Incidencias", description = "Gestión de incidencias durante entregas")
public class IncidenciaController {

    private final IncidenciaService incidenciaService;

    @org.springframework.beans.factory.annotation.Autowired
    public IncidenciaController(IncidenciaService incidenciaService) {
        this.incidenciaService = incidenciaService;
    }

    @GetMapping
    @Operation(summary = "Listar todas las incidencias")
    public ResponseEntity<List<IncidenciaDTO>> findAll() {
        return ResponseEntity.ok(incidenciaService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener incidencia por ID")
    public ResponseEntity<IncidenciaDTO> findById(@PathVariable String id) {
        return ResponseEntity.ok(incidenciaService.findById(id));
    }

    @GetMapping("/pedido/{pedidoId}")
    @Operation(summary = "Listar incidencias por pedido")
    public ResponseEntity<List<IncidenciaDTO>> findByPedido(@PathVariable String pedidoId) {
        return ResponseEntity.ok(incidenciaService.findByPedido(pedidoId));
    }

    @GetMapping("/repartidor/{repartidorId}")
    @Operation(summary = "Listar incidencias por repartidor")
    public ResponseEntity<List<IncidenciaDTO>> findByRepartidor(@PathVariable String repartidorId) {
        return ResponseEntity.ok(incidenciaService.findByRepartidor(repartidorId));
    }

    @GetMapping("/tipo/{tipo}")
    @Operation(summary = "Listar incidencias por tipo")
    public ResponseEntity<List<IncidenciaDTO>> findByTipo(@PathVariable TipoIncidencia tipo) {
        return ResponseEntity.ok(incidenciaService.findByTipo(tipo));
    }

    @PostMapping
    @Operation(summary = "Registrar nueva incidencia")
    public ResponseEntity<IncidenciaDTO> save(@Valid @RequestBody IncidenciaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(incidenciaService.save(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar incidencia")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        incidenciaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
