package com.ultimamilla.dto;

import com.ultimamilla.enums.TipoIncidencia;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class IncidenciaDTO {

    private String id;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    private LocalDateTime fecha;

    @NotBlank(message = "El ID del pedido es obligatorio")
    private String pedidoId;

    @NotBlank(message = "El ID del repartidor es obligatorio")
    private String repartidorId;

    private String repartidorNombre;

    @NotNull(message = "El tipo de incidencia es obligatorio")
    private TipoIncidencia tipo;
}
