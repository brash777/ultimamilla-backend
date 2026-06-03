package com.ultimamilla.model;

import com.ultimamilla.enums.EstadoEntrega;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Field;

/**
 * Representa una parada dentro de una ruta.
 * Se almacena como documento embebido dentro de Ruta.
 * Tiene su propio id para identificación dentro del array embebido.
 * Campos según diagrama de clases:
 *   id, direccion, latitud, longitud, ordenVisita, pedido (ref), estadoEntrega
 */
@Getter
@Setter
@NoArgsConstructor
public class Parada {

    /** ID único dentro del documento embebido */
    @Field("_id")
    private String id;

    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;

    private Double latitud;

    private Double longitud;

    private Integer ordenVisita;

    /** ID del pedido asociado a esta parada (referencia por ID, sin DBRef para embebido) */
    private String pedidoId;

    private EstadoEntrega estadoEntrega = EstadoEntrega.PENDIENTE;

    public Parada(String direccion, Double latitud, Double longitud, Integer ordenVisita, String pedidoId) {
        this.id = new org.bson.types.ObjectId().toHexString();
        this.direccion = direccion;
        this.latitud = latitud;
        this.longitud = longitud;
        this.ordenVisita = ordenVisita;
        this.pedidoId = pedidoId;
        this.estadoEntrega = EstadoEntrega.PENDIENTE;
    }
}
