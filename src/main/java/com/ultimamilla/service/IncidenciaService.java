package com.ultimamilla.service;

import com.ultimamilla.dto.IncidenciaDTO;
import com.ultimamilla.enums.TipoIncidencia;

import java.util.List;

public interface IncidenciaService {

    List<IncidenciaDTO> findAll();

    IncidenciaDTO findById(String id);

    IncidenciaDTO save(IncidenciaDTO dto);

    void delete(String id);

    List<IncidenciaDTO> findByPedido(String pedidoId);

    List<IncidenciaDTO> findByRepartidor(String repartidorId);

    List<IncidenciaDTO> findByTipo(TipoIncidencia tipo);
}
