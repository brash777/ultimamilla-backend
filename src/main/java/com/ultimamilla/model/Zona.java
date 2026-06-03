package com.ultimamilla.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "zonas")
public class Zona {
    @Id private String id;
    @NotBlank private String nombre;
    private String codigoPostal;
    @NotBlank private String ciudad;

    public Zona() {}
    public Zona(String nombre, String codigoPostal, String ciudad) {
        this.nombre = nombre; this.codigoPostal = codigoPostal; this.ciudad = ciudad;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCodigoPostal() { return codigoPostal; }
    public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
}
