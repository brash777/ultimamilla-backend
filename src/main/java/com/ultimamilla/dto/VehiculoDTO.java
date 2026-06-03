package com.ultimamilla.dto;

import com.ultimamilla.enums.TipoVehiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class VehiculoDTO {

    private String id;

    @NotBlank(message = "La placa es obligatoria")
    private String placa;

    @NotNull(message = "El tipo de vehículo es obligatorio")
    private TipoVehiculo tipo;

    @Positive(message = "La capacidad debe ser mayor a cero")
    private Double capacidadKg;

    private boolean disponible;
}
