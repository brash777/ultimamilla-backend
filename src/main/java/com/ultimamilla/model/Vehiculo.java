package com.ultimamilla.model;

import com.ultimamilla.enums.TipoVehiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Representa un vehículo utilizado para el reparto.
 * Colección: vehiculos
 */
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "vehiculos")
public class Vehiculo {

    @Id
    private String id;

    @NotBlank(message = "La placa es obligatoria")
    @Indexed(unique = true)
    private String placa;

    @NotNull(message = "El tipo de vehículo es obligatorio")
    private TipoVehiculo tipo;

    @Positive(message = "La capacidad debe ser mayor a cero")
    private Double capacidadKg;

    private boolean disponible = true;

    public Vehiculo(String placa, TipoVehiculo tipo, Double capacidadKg) {
        this.placa = placa;
        this.tipo = tipo;
        this.capacidadKg = capacidadKg;
        this.disponible = true;
    }
}
