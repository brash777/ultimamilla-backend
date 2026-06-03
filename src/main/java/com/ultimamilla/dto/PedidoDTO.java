package com.ultimamilla.dto;

import com.ultimamilla.enums.EstadoPedido;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para pedidos. Getters/Setters manuales para compatibilidad con Java 25.
 */
public class PedidoDTO {

    private String id;
    private LocalDateTime fechaCreacion;
    private EstadoPedido estado;

    @NotBlank(message = "El ID del cliente es obligatorio")
    private String clienteId;

    private String clienteNombre;
    private List<PaqueteDTO> paquetes;
    private String rutaId;

    public PedidoDTO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public EstadoPedido getEstado() { return estado; }
    public void setEstado(EstadoPedido estado) { this.estado = estado; }

    public String getClienteId() { return clienteId; }
    public void setClienteId(String clienteId) { this.clienteId = clienteId; }

    public String getClienteNombre() { return clienteNombre; }
    public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }

    public List<PaqueteDTO> getPaquetes() { return paquetes; }
    public void setPaquetes(List<PaqueteDTO> paquetes) { this.paquetes = paquetes; }

    public String getRutaId() { return rutaId; }
    public void setRutaId(String rutaId) { this.rutaId = rutaId; }
}
