package com.ultimamilla.service.impl;

import com.ultimamilla.dto.ParadaDTO;
import com.ultimamilla.dto.RutaDTO;
import com.ultimamilla.enums.EstadoEntrega;
import com.ultimamilla.enums.EstadoPedido;
import com.ultimamilla.enums.EstadoRuta;
import com.ultimamilla.exception.BusinessException;
import com.ultimamilla.exception.ResourceNotFoundException;
import com.ultimamilla.model.*;
import com.ultimamilla.repository.*;
import com.ultimamilla.service.RutaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RutaServiceImpl implements RutaService {

    private final RutaRepository rutaRepository;
    private final ZonaRepository zonaRepository;
    private final RepartidorRepository repartidorRepository;
    private final VehiculoRepository vehiculoRepository;
    private final PedidoRepository pedidoRepository;

    @org.springframework.beans.factory.annotation.Autowired
    public RutaServiceImpl(RutaRepository rutaRepository, ZonaRepository zonaRepository,
                           RepartidorRepository repartidorRepository, VehiculoRepository vehiculoRepository,
                           PedidoRepository pedidoRepository) {
        this.rutaRepository = rutaRepository;
        this.zonaRepository = zonaRepository;
        this.repartidorRepository = repartidorRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public List<RutaDTO> findAll() {
        return rutaRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public RutaDTO findById(String id) {
        return toDTO(getRutaOrThrow(id));
    }

    @Override
    public RutaDTO save(RutaDTO dto) {
        Zona zona = zonaRepository.findById(dto.getZonaId())
                .orElseThrow(() -> new ResourceNotFoundException("Zona", dto.getZonaId()));

        Ruta ruta = new Ruta();
        ruta.setZona(zona);
        ruta.setEstado(EstadoRuta.PLANIFICADA);

        if (dto.getRepartidorId() != null) {
            Repartidor repartidor = repartidorRepository.findById(dto.getRepartidorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Repartidor", dto.getRepartidorId()));
            if (!repartidor.isDisponible()) {
                throw new BusinessException("El repartidor no está disponible");
            }
            ruta.setRepartidor(repartidor);
        }

        if (dto.getVehiculoId() != null) {
            Vehiculo vehiculo = vehiculoRepository.findById(dto.getVehiculoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Vehiculo", dto.getVehiculoId()));
            if (!vehiculo.isDisponible()) {
                throw new BusinessException("El vehículo no está disponible");
            }
            ruta.setVehiculo(vehiculo);
        }

        // Agregar paradas si vienen en el DTO
        if (dto.getParadas() != null) {
            List<Parada> paradas = dto.getParadas().stream()
                    .map(p -> new Parada(p.getDireccion(), p.getLatitud(), p.getLongitud(),
                            p.getOrdenVisita(), p.getPedidoId()))
                    .collect(Collectors.toList());
            ruta.setParadas(paradas);

            // Vincular pedidos a esta ruta y marcarlos como EN_RUTA
            dto.getParadas().forEach(p -> {
                pedidoRepository.findById(p.getPedidoId()).ifPresent(pedido -> {
                    pedido.setRuta(ruta);
                    pedido.setEstado(EstadoPedido.EN_RUTA);
                    pedidoRepository.save(pedido);
                });
            });
        }

        return toDTO(rutaRepository.save(ruta));
    }

    @Override
    public RutaDTO update(String id, RutaDTO dto) {
        Ruta ruta = getRutaOrThrow(id);
        if (dto.getEstado() != null) {
            ruta.setEstado(dto.getEstado());
        }
        return toDTO(rutaRepository.save(ruta));
    }

    @Override
    public void delete(String id) {
        rutaRepository.delete(getRutaOrThrow(id));
    }

    @Override
    public List<RutaDTO> findByRepartidor(String repartidorId) {
        return rutaRepository.findByRepartidorId(repartidorId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<RutaDTO> findByEstado(EstadoRuta estado) {
        return rutaRepository.findByEstado(estado).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public RutaDTO cambiarEstado(String id, EstadoRuta estado) {
        Ruta ruta = getRutaOrThrow(id);
        ruta.setEstado(estado);

        // Si la ruta se completa, liberar repartidor y vehículo
        if (estado == EstadoRuta.COMPLETADA) {
            if (ruta.getRepartidor() != null) {
                ruta.getRepartidor().setDisponible(true);
                repartidorRepository.save(ruta.getRepartidor());
            }
            if (ruta.getVehiculo() != null) {
                ruta.getVehiculo().setDisponible(true);
                vehiculoRepository.save(ruta.getVehiculo());
            }
        }

        return toDTO(rutaRepository.save(ruta));
    }

    @Override
    public RutaDTO agregarParada(String rutaId, ParadaDTO paradaDTO) {
        Ruta ruta = getRutaOrThrow(rutaId);
        Parada parada = new Parada(
                paradaDTO.getDireccion(),
                paradaDTO.getLatitud(),
                paradaDTO.getLongitud(),
                paradaDTO.getOrdenVisita(),
                paradaDTO.getPedidoId()
        );
        ruta.getParadas().add(parada);
        return toDTO(rutaRepository.save(ruta));
    }

    @Override
    public RutaDTO actualizarEstadoParada(String rutaId, int ordenVisita, String estadoEntregaStr) {
        Ruta ruta = getRutaOrThrow(rutaId);
        EstadoEntrega nuevoEstado = EstadoEntrega.valueOf(estadoEntregaStr.toUpperCase());

        ruta.getParadas().stream()
                .filter(p -> p.getOrdenVisita() != null && p.getOrdenVisita() == ordenVisita)
                .findFirst()
                .ifPresentOrElse(
                        p -> {
                            p.setEstadoEntrega(nuevoEstado);
                            // Actualizar el estado del pedido asociado
                            if (nuevoEstado == EstadoEntrega.ENTREGADO) {
                                pedidoRepository.findById(p.getPedidoId()).ifPresent(pedido -> {
                                    pedido.setEstado(EstadoPedido.ENTREGADO);
                                    pedidoRepository.save(pedido);
                                });
                            } else if (nuevoEstado == EstadoEntrega.FALLIDO) {
                                pedidoRepository.findById(p.getPedidoId()).ifPresent(pedido -> {
                                    pedido.setEstado(EstadoPedido.FALLIDO);
                                    pedidoRepository.save(pedido);
                                });
                            }
                        },
                        () -> { throw new ResourceNotFoundException("Parada con orden " + ordenVisita + " no encontrada en la ruta " + rutaId); }
                );

        return toDTO(rutaRepository.save(ruta));
    }

    @Override
    public RutaDTO asignarRepartidorYVehiculo(String rutaId, String repartidorId, String vehiculoId) {
        Ruta ruta = getRutaOrThrow(rutaId);

        Repartidor repartidor = repartidorRepository.findById(repartidorId)
                .orElseThrow(() -> new ResourceNotFoundException("Repartidor", repartidorId));
        if (!repartidor.isDisponible()) {
            throw new BusinessException("El repartidor no está disponible");
        }

        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehiculo", vehiculoId));
        if (!vehiculo.isDisponible()) {
            throw new BusinessException("El vehículo no está disponible");
        }

        ruta.setRepartidor(repartidor);
        ruta.setVehiculo(vehiculo);

        // Marcar como no disponibles mientras están en ruta
        repartidor.setDisponible(false);
        vehiculo.setDisponible(false);
        repartidorRepository.save(repartidor);
        vehiculoRepository.save(vehiculo);

        return toDTO(rutaRepository.save(ruta));
    }

    private Ruta getRutaOrThrow(String id) {
        return rutaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ruta", id));
    }

    private RutaDTO toDTO(Ruta r) {
        RutaDTO dto = new RutaDTO();
        dto.setId(r.getId());
        dto.setEstado(r.getEstado());
        dto.setFechaAsignada(r.getFechaAsignada());
        if (r.getZona() != null) {
            dto.setZonaId(r.getZona().getId());
            dto.setZonaNombre(r.getZona().getNombre());
        }
        if (r.getRepartidor() != null) {
            dto.setRepartidorId(r.getRepartidor().getId());
            dto.setRepartidorNombre(r.getRepartidor().getNombre());
        }
        if (r.getVehiculo() != null) {
            dto.setVehiculoId(r.getVehiculo().getId());
            dto.setVehiculoPlaca(r.getVehiculo().getPlaca());
        }
        if (r.getParadas() != null) {
            List<ParadaDTO> paradasDTO = r.getParadas().stream()
                    .map(p -> new ParadaDTO(p.getDireccion(), p.getLatitud(), p.getLongitud(),
                            p.getOrdenVisita(), p.getPedidoId(), p.getEstadoEntrega()))
                    .collect(Collectors.toList());
            dto.setParadas(paradasDTO);
        }
        return dto;
    }
}
