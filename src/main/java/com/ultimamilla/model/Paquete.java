package com.ultimamilla.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Field;

public class Paquete {
    @Field("_id") private String id;
    @Positive private Double peso;
    @NotBlank private String dimensiones;
    private String descripcion;

    public Paquete() {}
    public Paquete(Double peso, String dimensiones, String descripcion) {
        this.id = new ObjectId().toHexString();
        this.peso = peso; this.dimensiones = dimensiones; this.descripcion = descripcion;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }
    public String getDimensiones() { return dimensiones; }
    public void setDimensiones(String dimensiones) { this.dimensiones = dimensiones; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
