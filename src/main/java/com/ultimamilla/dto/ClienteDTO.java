package com.ultimamilla.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class ClienteDTO {
    private String id;
    @NotBlank private String nombre;
    @Email @NotBlank private String email;
    @NotBlank private String telefono;
    private String direccionDefault;

    public ClienteDTO() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getDireccionDefault() { return direccionDefault; }
    public void setDireccionDefault(String d) { this.direccionDefault = d; }
}
