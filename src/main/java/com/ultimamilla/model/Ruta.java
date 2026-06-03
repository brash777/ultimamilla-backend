package com.ultimamilla.model;

import com.ultimamilla.enums.EstadoRuta;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "rutas")
public class Ruta {
    @Id private String id;
    @DBRef private Zona zona;
    @DBRef private Repartidor repartidor;
    @DBRef private Vehiculo vehiculo;
    private List<Parada> paradas = new ArrayList<>();
    private EstadoRuta estado = EstadoRuta.PLANIFICADA;
    private LocalDate fechaAsignada = LocalDate.now();

    public Ruta() {}
    public Ruta(Zona zona, Repartidor repartidor, Vehiculo vehiculo) {
        this.zona = zona; this.repartidor = repartidor; this.vehiculo = vehiculo;
        this.estado = EstadoRuta.PLANIFICADA; this.fechaAsignada = LocalDate.now();
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Zona getZona() { return zona; }
    public void setZona(Zona zona) { this.zona = zona; }
    public Repartidor getRepartidor() { return repartidor; }
    public void setRepartidor(Repartidor repartidor) { this.repartidor = repartidor; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public void setVehiculo(Vehiculo vehiculo) { this.vehiculo = vehiculo; }
    public List<Parada> getParadas() { return paradas; }
    public void setParadas(List<Parada> paradas) { this.paradas = paradas; }
    public EstadoRuta getEstado() { return estado; }
    public void setEstado(EstadoRuta estado) { this.estado = estado; }
    public LocalDate getFechaAsignada() { return fechaAsignada; }
    public void setFechaAsignada(LocalDate fechaAsignada) { this.fechaAsignada = fechaAsignada; }
}
