package com.ultimamilla.service.impl;

import com.ultimamilla.dto.PaqueteDTO;
import com.ultimamilla.dto.PedidoDTO;
import com.ultimamilla.enums.EstadoPedido;
import com.ultimamilla.exception.ResourceNotFoundException;
import com.ultimamilla.model.Cliente;
import com.ultimamilla.model.Paquete;
import com.ultimamilla.model.Pedido;
import com.ultimamilla.repository.ClienteRepository;
import com.ultimamilla.repository.PedidoRepository;
import com.ultimamilla.service.NotificacionService;
import com.ultimamilla.service.PedidoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoServiceImpl implements PedidoService {

    private static final Logger log = LoggerFactory.getLogger(PedidoServiceImpl.class);

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final NotificacionService notificacionService;

    @org.springframework.beans.factory.annotation.Autowired
    public PedidoServiceImpl(PedidoRepository pedidoRepository, ClienteRepository clienteRepository, NotificacionService notificacionService) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.notificacionService = notificacionService;
    }

    @Override
    public List<PedidoDTO> findAll() {
        return pedidoRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public PedidoDTO findById(String id) {
        return toDTO(getPedidoOrThrow(id));
    }

    @Override
    public PedidoDTO save(PedidoDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", dto.getClienteId()));

        Pedido pedido = new Pedido(cliente);

        if (dto.getPaquetes() != null) {
            List<Paquete> paquetes = dto.getPaquetes().stream()
                    .map(p -> new Paquete(p.getPeso(), p.getDimensiones(), p.getDescripcion()))
                    .collect(Collectors.toList()); // el constructor genera su propio ObjectId
            pedido.setPaquetes(paquetes);
        }

        Pedido saved = pedidoRepository.save(pedido);

        try {
            notificacionService.notificarPedidoCreado(saved);
        } catch (Exception e) {
            log.warn("No se pudo enviar notificación para pedido {}: {}", saved.getId(), e.getMessage());
        }

        return toDTO(saved);
    }

    @Override
    public PedidoDTO update(String id, PedidoDTO dto) {
        Pedido pedido = getPedidoOrThrow(id);
        if (dto.getEstado() != null) {
            pedido.setEstado(dto.getEstado());
        }
        return toDTO(pedidoRepository.save(pedido));
    }

    @Override
    public void delete(String id) {
        pedidoRepository.delete(getPedidoOrThrow(id));
    }

    @Override
    public List<PedidoDTO> findByCliente(String clienteId) {
        return pedidoRepository.findByClienteId(clienteId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<PedidoDTO> findByEstado(EstadoPedido estado) {
        return pedidoRepository.findByEstado(estado).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public PedidoDTO cambiarEstado(String id, EstadoPedido estado) {
        Pedido pedido = getPedidoOrThrow(id);
        pedido.setEstado(estado);
        Pedido saved = pedidoRepository.save(pedido);
        try {
            notificacionService.notificarCambioEstadoPedido(saved);
        } catch (Exception e) {
            log.warn("No se pudo enviar notificación de estado para pedido {}: {}", saved.getId(), e.getMessage());
        }
        return toDTO(saved);
    }

    @Override
    public List<PedidoDTO> findSinRuta() {
        return pedidoRepository.findSinRutaPorEstado(EstadoPedido.CONFIRMADO)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    private Pedido getPedidoOrThrow(String id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido", id));
    }

    private PedidoDTO toDTO(Pedido p) {
        PedidoDTO dto = new PedidoDTO();
        dto.setId(p.getId());
        dto.setFechaCreacion(p.getFechaCreacion());
        dto.setEstado(p.getEstado());
        if (p.getCliente() != null) {
            dto.setClienteId(p.getCliente().getId());
            dto.setClienteNombre(p.getCliente().getNombre());
        }
        if (p.getPaquetes() != null) {
            dto.setPaquetes(p.getPaquetes().stream()
                    .map(pk -> {
                        PaqueteDTO pkDto = new PaqueteDTO();
                        pkDto.setId(pk.getId());
                        pkDto.setPeso(pk.getPeso());
                        pkDto.setDimensiones(pk.getDimensiones());
                        pkDto.setDescripcion(pk.getDescripcion());
                        return pkDto;
                    })
                    .collect(Collectors.toList()));
        }
        if (p.getRuta() != null) {
            dto.setRutaId(p.getRuta().getId());
        }
        return dto;
    }
}
