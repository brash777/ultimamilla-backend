package com.ultimamilla.service;

import com.ultimamilla.dto.RepartidorDTO;

import java.util.List;

public interface RepartidorService {

    List<RepartidorDTO> findAll();

    RepartidorDTO findById(String id);

    RepartidorDTO save(RepartidorDTO dto);

    RepartidorDTO update(String id, RepartidorDTO dto);

    void delete(String id);

    List<RepartidorDTO> findDisponibles();

    RepartidorDTO asignarZona(String repartidorId, String zonaId);

    RepartidorDTO cambiarDisponibilidad(String id, boolean disponible);
}
