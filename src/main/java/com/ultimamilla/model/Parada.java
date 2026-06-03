package com.ultimamilla.model;

import com.ultimamilla.enums.EstadoEntrega;
import jakarta.validation.constraints.NotBlank;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Field;

public class Parada {
    @Field("_id") private String id;
    @NotBlank private String direccion;
    private Double latitud;
    private Double longitud;
    private Integer ordenVisita;
    private String pedidoId;
    private EstadoEntrega estadoEntrega = EstadoEntrega.PENDIENTE;

    public Parada() {}
    public Parada(String direccion, Double latitud, Double longitud, Integer ordenVisita, String pedidoId) {
        this.id = new ObjectId().toHexString();
        this.direccion = direccion; this.latitud = latitud; this.longitud = longitud;
        this.ordenVisita = ordenVisita; this.pedidoId = pedidoId;
        this.estadoEntrega = EstadoEntrega.PENDIENTE;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public Double getLatitud() { return latitud; }
    public void setLatitud(Double latitud) { this.latitud = latitud; }
    public Double getLongitud() { return longitud; }
    public void setLongitud(Double longitud) { this.longitud = longitud; }
    public Integer getOrdenVisita() { return ordenVisita; }
    public void setOrdenVisita(Integer ordenVisita) { this.ordenVisita = ordenVisita; }
    public String getPedidoId() { return pedidoId; }
    public void setPedidoId(String pedidoId) { this.pedidoId = pedidoId; }
    public EstadoEntrega getEstadoEntrega() { return estadoEntrega; }
    public void setEstadoEntrega(EstadoEntrega estadoEntrega) { this.estadoEntrega = estadoEntrega; }
}
