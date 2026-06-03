package com.ultimamilla.service;

import com.ultimamilla.dto.PedidoDTO;
import com.ultimamilla.enums.EstadoPedido;

import java.util.List;

public interface PedidoService {

    List<PedidoDTO> findAll();

    PedidoDTO findById(String id);

    PedidoDTO save(PedidoDTO dto);

    PedidoDTO update(String id, PedidoDTO dto);

    void delete(String id);

    List<PedidoDTO> findByCliente(String clienteId);

    List<PedidoDTO> findByEstado(EstadoPedido estado);

    PedidoDTO cambiarEstado(String id, EstadoPedido estado);

    List<PedidoDTO> findSinRuta();
}
