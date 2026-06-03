package com.ultimamilla.service.impl;

import com.ultimamilla.dto.RepartidorDTO;
import com.ultimamilla.exception.BusinessException;
import com.ultimamilla.exception.ResourceNotFoundException;
import com.ultimamilla.model.Repartidor;
import com.ultimamilla.model.Zona;
import com.ultimamilla.repository.RepartidorRepository;
import com.ultimamilla.repository.ZonaRepository;
import com.ultimamilla.service.RepartidorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RepartidorServiceImpl implements RepartidorService {

    private final RepartidorRepository repartidorRepository;
    private final ZonaRepository zonaRepository;

    @org.springframework.beans.factory.annotation.Autowired
    public RepartidorServiceImpl(RepartidorRepository repartidorRepository, ZonaRepository zonaRepository) {
        this.repartidorRepository = repartidorRepository;
        this.zonaRepository = zonaRepository;
    }

    @Override
    public List<RepartidorDTO> findAll() {
        return repartidorRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public RepartidorDTO findById(String id) {
        return toDTO(getRepartidorOrThrow(id));
    }

    @Override
    public RepartidorDTO save(RepartidorDTO dto) {
        if (repartidorRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Ya existe un repartidor con el email: " + dto.getEmail());
        }
        if (repartidorRepository.existsByLicencia(dto.getLicencia())) {
            throw new BusinessException("Ya existe un repartidor con la licencia: " + dto.getLicencia());
        }
        Repartidor repartidor = new Repartidor(dto.getNombre(), dto.getEmail(), dto.getTelefono(), dto.getLicencia());
        if (dto.getZonaId() != null) {
            Zona zona = zonaRepository.findById(dto.getZonaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Zona", dto.getZonaId()));
            repartidor.setZonaAsignada(zona);
        }
        return toDTO(repartidorRepository.save(repartidor));
    }

    @Override
    public RepartidorDTO update(String id, RepartidorDTO dto) {
        Repartidor repartidor = getRepartidorOrThrow(id);
        if (!repartidor.getEmail().equals(dto.getEmail()) && repartidorRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Ya existe un repartidor con el email: " + dto.getEmail());
        }
        repartidor.setNombre(dto.getNombre());
        repartidor.setEmail(dto.getEmail());
        repartidor.setTelefono(dto.getTelefono());
        repartidor.setLicencia(dto.getLicencia());
        repartidor.setDisponible(dto.isDisponible());
        if (dto.getZonaId() != null) {
            Zona zona = zonaRepository.findById(dto.getZonaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Zona", dto.getZonaId()));
            repartidor.setZonaAsignada(zona);
        }
        return toDTO(repartidorRepository.save(repartidor));
    }

    @Override
    public void delete(String id) {
        repartidorRepository.delete(getRepartidorOrThrow(id));
    }

    @Override
    public List<RepartidorDTO> findDisponibles() {
        return repartidorRepository.findByDisponibleTrue().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public RepartidorDTO asignarZona(String repartidorId, String zonaId) {
        Repartidor repartidor = getRepartidorOrThrow(repartidorId);
        Zona zona = zonaRepository.findById(zonaId)
                .orElseThrow(() -> new ResourceNotFoundException("Zona", zonaId));
        repartidor.setZonaAsignada(zona);
        return toDTO(repartidorRepository.save(repartidor));
    }

    @Override
    public RepartidorDTO cambiarDisponibilidad(String id, boolean disponible) {
        Repartidor repartidor = getRepartidorOrThrow(id);
        repartidor.setDisponible(disponible);
        return toDTO(repartidorRepository.save(repartidor));
    }

    private Repartidor getRepartidorOrThrow(String id) {
        return repartidorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Repartidor", id));
    }

    private RepartidorDTO toDTO(Repartidor r) {
        RepartidorDTO dto = new RepartidorDTO();
        dto.setId(r.getId());
        dto.setNombre(r.getNombre());
        dto.setEmail(r.getEmail());
        dto.setTelefono(r.getTelefono());
        dto.setLicencia(r.getLicencia());
        dto.setDisponible(r.isDisponible());
        if (r.getZonaAsignada() != null) {
            dto.setZonaId(r.getZonaAsignada().getId());
            dto.setZonaNombre(r.getZonaAsignada().getNombre());
        }
        return dto;
    }
}
