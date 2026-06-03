package com.ultimamilla.service.impl;

import com.ultimamilla.dto.PagoDTO;
import com.ultimamilla.enums.EstadoPago;
import com.ultimamilla.exception.BusinessException;
import com.ultimamilla.exception.ResourceNotFoundException;
import com.ultimamilla.model.Pago;
import com.ultimamilla.model.Pedido;
import com.ultimamilla.repository.PagoRepository;
import com.ultimamilla.repository.PedidoRepository;
import com.ultimamilla.service.PagoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación del servicio de pagos.
 * Simula integración con un sistema de pagos externo (valida pago).
 */
@Service
public class PagoServiceImpl implements PagoService {

    private static final Logger log = LoggerFactory.getLogger(PagoServiceImpl.class);

    private final PagoRepository pagoRepository;
    private final PedidoRepository pedidoRepository;

    @org.springframework.beans.factory.annotation.Autowired
    public PagoServiceImpl(PagoRepository pagoRepository, PedidoRepository pedidoRepository) {
        this.pagoRepository = pagoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public PagoDTO crearPago(PagoDTO dto) {
        Pedido pedido = pedidoRepository.findById(dto.getPedidoId())
                .orElseThrow(() -> new ResourceNotFoundException("Pedido", dto.getPedidoId()));

        // Verificar que no exista ya un pago aprobado para este pedido
        pagoRepository.findByPedidoId(dto.getPedidoId()).ifPresent(p -> {
            if (p.getEstadoPago() == EstadoPago.APROBADO) {
                throw new BusinessException("El pedido ya tiene un pago aprobado");
            }
        });

        Pago pago = new Pago(pedido, dto.getMonto(), dto.getMetodoPago());
        pago.setDescripcion(dto.getDescripcion());
        return toDTO(pagoRepository.save(pago));
    }

    @Override
    public PagoDTO findById(String id) {
        return toDTO(getPagoOrThrow(id));
    }

    @Override
    public PagoDTO findByPedido(String pedidoId) {
        return pagoRepository.findByPedidoId(pedidoId)
                .map(this::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Pago para pedido", pedidoId));
    }

    @Override
    public List<PagoDTO> findByEstado(EstadoPago estado) {
        return pagoRepository.findByEstadoPago(estado)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public PagoDTO validarPago(String pagoId, String referenciaPago) {
        Pago pago = getPagoOrThrow(pagoId);

        // Simulación de validación con sistema externo de pagos
        // En producción aquí iría la llamada real a la API de pagos
        log.info("Validando pago {} con referencia {} en sistema externo", pagoId, referenciaPago);

        boolean pagoAprobado = referenciaPago != null && !referenciaPago.isBlank();

        if (pagoAprobado) {
            pago.setReferenciaPago(referenciaPago);
            pago.setEstadoPago(EstadoPago.APROBADO);
            pago.setFechaPago(LocalDateTime.now());
            log.info("Pago {} aprobado con referencia {}", pagoId, referenciaPago);
        } else {
            pago.setEstadoPago(EstadoPago.RECHAZADO);
            log.warn("Pago {} rechazado", pagoId);
        }

        return toDTO(pagoRepository.save(pago));
    }

    @Override
    public PagoDTO actualizarEstado(String id, EstadoPago estado) {
        Pago pago = getPagoOrThrow(id);
        pago.setEstadoPago(estado);
        return toDTO(pagoRepository.save(pago));
    }

    private Pago getPagoOrThrow(String id) {
        return pagoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pago", id));
    }

    private PagoDTO toDTO(Pago p) {
        PagoDTO dto = new PagoDTO();
        dto.setId(p.getId());
        dto.setMonto(p.getMonto());
        dto.setMetodoPago(p.getMetodoPago());
        dto.setEstadoPago(p.getEstadoPago());
        dto.setReferenciaPago(p.getReferenciaPago());
        dto.setFechaPago(p.getFechaPago());
        dto.setDescripcion(p.getDescripcion());
        if (p.getPedido() != null) {
            dto.setPedidoId(p.getPedido().getId());
        }
        return dto;
    }
}
