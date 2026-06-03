package com.ultimamilla.service.impl;

import com.ultimamilla.dto.ZonaDTO;
import com.ultimamilla.exception.BusinessException;
import com.ultimamilla.exception.ResourceNotFoundException;
import com.ultimamilla.model.Zona;
import com.ultimamilla.repository.ZonaRepository;
import com.ultimamilla.service.ZonaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ZonaServiceImpl implements ZonaService {

    private final ZonaRepository zonaRepository;

    @Override
    public List<ZonaDTO> findAll() {
        return zonaRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public ZonaDTO findById(String id) {
        return toDTO(getZonaOrThrow(id));
    }

    @Override
    public ZonaDTO save(ZonaDTO dto) {
        if (zonaRepository.existsByNombre(dto.getNombre())) {
            throw new BusinessException("Ya existe una zona con el nombre: " + dto.getNombre());
        }
        Zona zona = new Zona(dto.getNombre(), dto.getCodigoPostal(), dto.getCiudad());
        return toDTO(zonaRepository.save(zona));
    }

    @Override
    public ZonaDTO update(String id, ZonaDTO dto) {
        Zona zona = getZonaOrThrow(id);
        zona.setNombre(dto.getNombre());
        zona.setCodigoPostal(dto.getCodigoPostal());
        zona.setCiudad(dto.getCiudad());
        return toDTO(zonaRepository.save(zona));
    }

    @Override
    public void delete(String id) {
        zonaRepository.delete(getZonaOrThrow(id));
    }

    private Zona getZonaOrThrow(String id) {
        return zonaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Zona", id));
    }

    private ZonaDTO toDTO(Zona z) {
        return new ZonaDTO(z.getId(), z.getNombre(), z.getCodigoPostal(), z.getCiudad());
    }
}
