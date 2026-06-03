package com.ultimamilla.model;

import com.ultimamilla.enums.TipoIncidencia;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "incidencias")
public class Incidencia {
    @Id private String id;
    @NotBlank private String descripcion;
    private LocalDateTime fecha = LocalDateTime.now();
    @DBRef private Pedido pedido;
    @DBRef private Repartidor repartidor;
    @NotNull private TipoIncidencia tipo;

    public Incidencia() {}
    public Incidencia(String descripcion, Pedido pedido, Repartidor repartidor, TipoIncidencia tipo) {
        this.descripcion = descripcion; this.pedido = pedido;
        this.repartidor = repartidor; this.tipo = tipo;
        this.fecha = LocalDateTime.now();
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }
    public Repartidor getRepartidor() { return repartidor; }
    public void setRepartidor(Repartidor repartidor) { this.repartidor = repartidor; }
    public TipoIncidencia getTipo() { return tipo; }
    public void setTipo(TipoIncidencia tipo) { this.tipo = tipo; }
}
