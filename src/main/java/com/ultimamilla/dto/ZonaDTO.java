package com.ultimamilla.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ZonaDTO {

    private String id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String codigoPostal;

    @NotBlank(message = "La ciudad es obligatoria")
    private String ciudad;
}
