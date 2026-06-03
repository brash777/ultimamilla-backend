package com.ultimamilla.service;

import com.ultimamilla.dto.RutaOptimizadaDTO;

import java.util.List;

public interface GoogleMapsService {

    /** Obtiene la distancia y duración entre dos direcciones */
    RutaOptimizadaDTO calcularRuta(String origen, String destino);

    /** Geocodifica una dirección y retorna latitud/longitud */
    double[] geocodificarDireccion(String direccion);

    /** Optimiza el orden de paradas para una ruta (Travelling Salesman simplificado) */
    List<String> optimizarOrdenParadas(List<String> direcciones);
}
