package com.ultimamilla.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Cliente/Remitente. Colección: clientes
 * Duplica campos de Persona para evitar problemas de Lombok con herencia en MongoDB.
 */
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "clientes")
public class Cliente extends Persona {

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

    private String direccionDefault;

    public Cliente(String nombre, String email, String telefono, String direccionDefault) {
        super(nombre, email, telefono);
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.direccionDefault = direccionDefault;
    }
}
