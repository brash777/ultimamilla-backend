package com.ultimamilla.model;

import com.ultimamilla.enums.EstadoRuta;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa una ruta de reparto en MongoDB.
 * Colección: rutas
 * Las paradas se almacenan embebidas. Repartidor, Vehiculo y Zona se referencian con @DBRef.
 */
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "rutas")
public class Ruta {

    @Id
    private String id;

    @DBRef
    private Zona zona;

    @DBRef
    private Repartidor repartidor;

    @DBRef
    private Vehiculo vehiculo;

    /** Paradas embebidas en la ruta */
    private List<Parada> paradas = new ArrayList<>();

    private EstadoRuta estado = EstadoRuta.PLANIFICADA;

    private LocalDate fechaAsignada = LocalDate.now();

    public Ruta(Zona zona, Repartidor repartidor, Vehiculo vehiculo) {
        this.zona = zona;
        this.repartidor = repartidor;
        this.vehiculo = vehiculo;
        this.estado = EstadoRuta.PLANIFICADA;
        this.fechaAsignada = LocalDate.now();
    }
}
