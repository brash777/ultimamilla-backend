package com.ultimamilla.dto;

import com.ultimamilla.enums.EstadoRuta;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.List;

public class RutaDTO {
    private String id;
    @NotBlank private String zonaId;
    private String zonaNombre;
    private String repartidorId;
    private String repartidorNombre;
    private String vehiculoId;
    private String vehiculoPlaca;
    private EstadoRuta estado;
    private LocalDate fechaAsignada;
    private List<ParadaDTO> paradas;

    public RutaDTO() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getZonaId() { return zonaId; }
    public void setZonaId(String zonaId) { this.zonaId = zonaId; }
    public String getZonaNombre() { return zonaNombre; }
    public void setZonaNombre(String zonaNombre) { this.zonaNombre = zonaNombre; }
    public String getRepartidorId() { return repartidorId; }
    public void setRepartidorId(String repartidorId) { this.repartidorId = repartidorId; }
    public String getRepartidorNombre() { return repartidorNombre; }
    public void setRepartidorNombre(String repartidorNombre) { this.repartidorNombre = repartidorNombre; }
    public String getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(String vehiculoId) { this.vehiculoId = vehiculoId; }
    public String getVehiculoPlaca() { return vehiculoPlaca; }
    public void setVehiculoPlaca(String vehiculoPlaca) { this.vehiculoPlaca = vehiculoPlaca; }
    public EstadoRuta getEstado() { return estado; }
    public void setEstado(EstadoRuta estado) { this.estado = estado; }
    public LocalDate getFechaAsignada() { return fechaAsignada; }
    public void setFechaAsignada(LocalDate fechaAsignada) { this.fechaAsignada = fechaAsignada; }
    public List<ParadaDTO> getParadas() { return paradas; }
    public void setParadas(List<ParadaDTO> paradas) { this.paradas = paradas; }
}
