package com.ultimamilla.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Representa una zona geográfica de reparto.
 * Colección: zonas
 */
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "zonas")
public class Zona {

    @Id
    private String id;

    @NotBlank(message = "El nombre de la zona es obligatorio")
    private String nombre;

    private String codigoPostal;

    @NotBlank(message = "La ciudad es obligatoria")
    private String ciudad;

    public Zona(String nombre, String codigoPostal, String ciudad) {
        this.nombre = nombre;
        this.codigoPostal = codigoPostal;
        this.ciudad = ciudad;
    }
}
