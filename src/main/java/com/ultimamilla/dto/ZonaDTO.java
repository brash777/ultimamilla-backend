package com.ultimamilla.dto;

import jakarta.validation.constraints.NotBlank;

public class ZonaDTO {
    private String id;
    @NotBlank private String nombre;
    private String codigoPostal;
    @NotBlank private String ciudad;

    public ZonaDTO() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCodigoPostal() { return codigoPostal; }
    public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
}
