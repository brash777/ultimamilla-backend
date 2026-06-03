package com.ultimamilla.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Field;

/**
 * Representa un paquete dentro de un pedido.
 * Se almacena como documento embebido dentro de Pedido.
 * Tiene su propio id para identificación dentro del array embebido.
 */
@Getter
@Setter
@NoArgsConstructor
public class Paquete {

    /** ID único dentro del documento embebido */
    @Field("_id")
    private String id;

    @Positive(message = "El peso debe ser mayor a cero")
    private Double peso;

    @NotBlank(message = "Las dimensiones son obligatorias")
    private String dimensiones;

    private String descripcion;

    public Paquete(Double peso, String dimensiones, String descripcion) {
        this.id = new org.bson.types.ObjectId().toHexString();
        this.peso = peso;
        this.dimensiones = dimensiones;
        this.descripcion = descripcion;
    }
}
