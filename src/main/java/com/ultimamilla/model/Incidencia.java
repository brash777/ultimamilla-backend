package com.ultimamilla.model;

import com.ultimamilla.enums.TipoIncidencia;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * Representa una incidencia reportada durante el proceso de entrega.
 * Colección: incidencias
 */
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "incidencias")
public class Incidencia {

    @Id
    private String id;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    private LocalDateTime fecha = LocalDateTime.now();

    @DBRef
    private Pedido pedido;

    @DBRef
    private Repartidor repartidor;

    @NotNull(message = "El tipo de incidencia es obligatorio")
    private TipoIncidencia tipo;

    public Incidencia(String descripcion, Pedido pedido, Repartidor repartidor, TipoIncidencia tipo) {
        this.descripcion = descripcion;
        this.pedido = pedido;
        this.repartidor = repartidor;
        this.tipo = tipo;
        this.fecha = LocalDateTime.now();
    }
}
