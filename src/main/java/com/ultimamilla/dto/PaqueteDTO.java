package com.ultimamilla.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class PaqueteDTO {
    private String id;
    @Positive private Double peso;
    @NotBlank private String dimensiones;
    private String descripcion;

    public PaqueteDTO() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Double getPeso() { return peso; }
    public void setPeso(Double peso) { this.peso = peso; }
    public String getDimensiones() { return dimensiones; }
    public void setDimensiones(String dimensiones) { this.dimensiones = dimensiones; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
