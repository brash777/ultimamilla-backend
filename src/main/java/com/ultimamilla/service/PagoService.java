package com.ultimamilla.service;

import com.ultimamilla.dto.PagoDTO;
import com.ultimamilla.enums.EstadoPago;

import java.util.List;

/**
 * Servicio de pagos. Se integra con el Sistema de Pagos externo
 * según el diagrama de contexto (valida pago).
 */
public interface PagoService {

    PagoDTO crearPago(PagoDTO dto);

    PagoDTO findById(String id);

    PagoDTO findByPedido(String pedidoId);

    List<PagoDTO> findByEstado(EstadoPago estado);

    /** Valida el pago contra el sistema externo y actualiza el estado */
    PagoDTO validarPago(String pagoId, String referenciaPago);

    PagoDTO actualizarEstado(String id, EstadoPago estado);
}
