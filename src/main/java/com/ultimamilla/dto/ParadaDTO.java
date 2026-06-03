package com.ultimamilla.dto;

import com.ultimamilla.enums.EstadoEntrega;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ParadaDTO {

    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;

    private Double latitud;
    private Double longitud;
    private Integer ordenVisita;

    @NotBlank(message = "El ID del pedido es obligatorio")
    private String pedidoId;

    private EstadoEntrega estadoEntrega;

    public ParadaDTO(String direccion, Double latitud, Double longitud,
                     Integer ordenVisita, String pedidoId, EstadoEntrega estadoEntrega) {
        this.direccion = direccion;
        this.latitud = latitud;
        this.longitud = longitud;
        this.ordenVisita = ordenVisita;
        this.pedidoId = pedidoId;
        this.estadoEntrega = estadoEntrega;
    }
}
