package com.ultimamilla.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO con el resultado de una consulta a Google Maps API.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RutaOptimizadaDTO {

    private String origen;
    private String destino;
    private String distanciaTexto;       // ej. "5.2 km"
    private long distanciaMetros;
    private String duracionTexto;        // ej. "15 mins"
    private long duracionSegundos;
    private String estado;               // OK, NOT_FOUND, etc.
}
