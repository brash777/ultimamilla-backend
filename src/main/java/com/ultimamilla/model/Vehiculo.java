package com.ultimamilla.model;

import com.ultimamilla.enums.TipoVehiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "vehiculos")
public class Vehiculo {
    @Id private String id;
    @NotBlank @Indexed(unique = true) private String placa;
    @NotNull private TipoVehiculo tipo;
    @Positive private Double capacidadKg;
    private boolean disponible = true;

    public Vehiculo() {}
    public Vehiculo(String placa, TipoVehiculo tipo, Double capacidadKg) {
        this.placa = placa; this.tipo = tipo; this.capacidadKg = capacidadKg; this.disponible = true;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public TipoVehiculo getTipo() { return tipo; }
    public void setTipo(TipoVehiculo tipo) { this.tipo = tipo; }
    public Double getCapacidadKg() { return capacidadKg; }
    public void setCapacidadKg(Double capacidadKg) { this.capacidadKg = capacidadKg; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
