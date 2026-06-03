package com.ultimamilla.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Cliente/Remitente - Colección: clientes
 * Los campos nombre, email, telefono vienen de Persona.
 * No se duplican para evitar Ambiguous field mapping en MongoDB.
 */
@Document(collection = "clientes")
public class Cliente extends Persona {

    @Id
    private String id;

    @Indexed(unique = true)
    private String direccionDefault;

    public Cliente() {}

    public Cliente(String nombre, String email, String telefono, String direccionDefault) {
        super(nombre, email, telefono);
        this.direccionDefault = direccionDefault;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getDireccionDefault() { return direccionDefault; }
    public void setDireccionDefault(String direccionDefault) { this.direccionDefault = direccionDefault; }
}
