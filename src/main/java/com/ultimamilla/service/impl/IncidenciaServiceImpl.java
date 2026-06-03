package com.ultimamilla.service.impl;

import com.ultimamilla.dto.IncidenciaDTO;
import com.ultimamilla.enums.TipoIncidencia;
import com.ultimamilla.exception.ResourceNotFoundException;
import com.ultimamilla.model.Incidencia;
import com.ultimamilla.model.Pedido;
import com.ultimamilla.model.Repartidor;
import com.ultimamilla.repository.IncidenciaRepository;
import com.ultimamilla.repository.PedidoRepository;
import com.ultimamilla.repository.RepartidorRepository;
import com.ultimamilla.service.IncidenciaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class IncidenciaServiceImpl implements IncidenciaService {

    private final IncidenciaRepository incidenciaRepository;
    private final PedidoRepository pedidoRepository;
    private final RepartidorRepository repartidorRepository;

    @org.springframework.beans.factory.annotation.Autowired
    public IncidenciaServiceImpl(IncidenciaRepository incidenciaRepository, PedidoRepository pedidoRepository, RepartidorRepository repartidorRepository) {
        this.incidenciaRepository = incidenciaRepository;
        this.pedidoRepository = pedidoRepository;
        this.repartidorRepository = repartidorRepository;
    }

    @Override
    public List<IncidenciaDTO> findAll() {
        return incidenciaRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public IncidenciaDTO findById(String id) {
        return toDTO(getIncidenciaOrThrow(id));
    }

    @Override
    public IncidenciaDTO save(IncidenciaDTO dto) {
        Pedido pedido = pedidoRepository.findById(dto.getPedidoId())
                .orElseThrow(() -> new ResourceNotFoundException("Pedido", dto.getPedidoId()));
        Repartidor repartidor = repartidorRepository.findById(dto.getRepartidorId())
                .orElseThrow(() -> new ResourceNotFoundException("Repartidor", dto.getRepartidorId()));

        Incidencia incidencia = new Incidencia(dto.getDescripcion(), pedido, repartidor, dto.getTipo());
        return toDTO(incidenciaRepository.save(incidencia));
    }

    @Override
    public void delete(String id) {
        incidenciaRepository.delete(getIncidenciaOrThrow(id));
    }

    @Override
    public List<IncidenciaDTO> findByPedido(String pedidoId) {
        return incidenciaRepository.findByPedidoId(pedidoId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<IncidenciaDTO> findByRepartidor(String repartidorId) {
        return incidenciaRepository.findByRepartidorId(repartidorId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<IncidenciaDTO> findByTipo(TipoIncidencia tipo) {
        return incidenciaRepository.findByTipo(tipo).stream().map(this::toDTO).collect(Collectors.toList());
    }

    private Incidencia getIncidenciaOrThrow(String id) {
        return incidenciaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Incidencia", id));
    }

    private IncidenciaDTO toDTO(Incidencia i) {
        IncidenciaDTO dto = new IncidenciaDTO();
        dto.setId(i.getId());
        dto.setDescripcion(i.getDescripcion());
        dto.setFecha(i.getFecha());
        dto.setTipo(i.getTipo());
        if (i.getPedido() != null) dto.setPedidoId(i.getPedido().getId());
        if (i.getRepartidor() != null) {
            dto.setRepartidorId(i.getRepartidor().getId());
            dto.setRepartidorNombre(i.getRepartidor().getNombre());
        }
        return dto;
    }
}
