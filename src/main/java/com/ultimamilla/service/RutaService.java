package com.ultimamilla.service;

import com.ultimamilla.dto.ParadaDTO;
import com.ultimamilla.dto.RutaDTO;
import com.ultimamilla.enums.EstadoRuta;

import java.util.List;

public interface RutaService {

    List<RutaDTO> findAll();

    RutaDTO findById(String id);

    RutaDTO save(RutaDTO dto);

    RutaDTO update(String id, RutaDTO dto);

    void delete(String id);

    List<RutaDTO> findByRepartidor(String repartidorId);

    List<RutaDTO> findByEstado(EstadoRuta estado);

    RutaDTO cambiarEstado(String id, EstadoRuta estado);

    RutaDTO agregarParada(String rutaId, ParadaDTO paradaDTO);

    RutaDTO actualizarEstadoParada(String rutaId, int ordenVisita, String estadoEntrega);

    RutaDTO asignarRepartidorYVehiculo(String rutaId, String repartidorId, String vehiculoId);
}
