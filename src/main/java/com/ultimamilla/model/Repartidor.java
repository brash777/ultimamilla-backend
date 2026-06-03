package com.ultimamilla.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "repartidores")
public class Repartidor extends Persona {

    @Id
    private String id;

    @NotBlank(message = "La licencia es obligatoria")
    @Indexed(unique = true)
    private String licencia;

    private boolean disponible = true;

    @DBRef
    private Zona zonaAsignada;

    public Repartidor() {}

    public Repartidor(String nombre, String email, String telefono, String licencia) {
        super(nombre, email, telefono);
        this.licencia = licencia;
        this.disponible = true;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getLicencia() { return licencia; }
    public void setLicencia(String licencia) { this.licencia = licencia; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public Zona getZonaAsignada() { return zonaAsignada; }
    public void setZonaAsignada(Zona zonaAsignada) { this.zonaAsignada = zonaAsignada; }
}