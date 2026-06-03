package com.ultimamilla.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Repartidor. Colección: repartidores
 * Duplica campos de Persona para evitar problemas de Lombok con herencia en MongoDB.
 */
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "repartidores")
public class Repartidor extends Persona {

    @Id
    private String id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Email
    @NotBlank(message = "El email es obligatorio")
    @Indexed(unique = true)
    private String email;

    @NotBlank(message = "El teléfono es obligatorio")
    private String telefono;

    @NotBlank(message = "La licencia es obligatoria")
    @Indexed(unique = true)
    private String licencia;

    private boolean disponible = true;

    @DBRef
    private Zona zonaAsignada;

    public Repartidor(String nombre, String email, String telefono, String licencia) {
        super(nombre, email, telefono);
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.licencia = licencia;
        this.disponible = true;
    }
}
