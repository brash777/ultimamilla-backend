package com.ultimamilla.service;

import com.ultimamilla.dto.VehiculoDTO;
import com.ultimamilla.enums.TipoVehiculo;

import java.util.List;

public interface VehiculoService {

    List<VehiculoDTO> findAll();

    VehiculoDTO findById(String id);

    VehiculoDTO save(VehiculoDTO dto);

    VehiculoDTO update(String id, VehiculoDTO dto);

    void delete(String id);

    List<VehiculoDTO> findDisponibles();

    List<VehiculoDTO> findByTipo(TipoVehiculo tipo);

    VehiculoDTO cambiarDisponibilidad(String id, boolean disponible);
}
