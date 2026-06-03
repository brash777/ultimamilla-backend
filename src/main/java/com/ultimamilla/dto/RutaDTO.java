package com.ultimamilla.dto;

import com.ultimamilla.enums.EstadoRuta;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class RutaDTO {

    private String id;

    @NotBlank(message = "El ID de la zona es obligatorio")
    private String zonaId;

    private String zonaNombre;
    private String repartidorId;
    private String repartidorNombre;
    private String vehiculoId;
    private String vehiculoPlaca;
    private EstadoRuta estado;
    private LocalDate fechaAsignada;
    private List<ParadaDTO> paradas;
}
