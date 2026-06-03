package com.ultimamilla.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PaqueteDTO {

    private String id;

    @Positive(message = "El peso debe ser mayor a cero")
    private Double peso;

    @NotBlank(message = "Las dimensiones son obligatorias")
    private String dimensiones;

    private String descripcion;
}
