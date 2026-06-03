package com.ultimamilla.service.impl;

import com.ultimamilla.dto.VehiculoDTO;
import com.ultimamilla.enums.TipoVehiculo;
import com.ultimamilla.exception.BusinessException;
import com.ultimamilla.exception.ResourceNotFoundException;
import com.ultimamilla.model.Vehiculo;
import com.ultimamilla.repository.VehiculoRepository;
import com.ultimamilla.service.VehiculoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository vehiculoRepository;

    @org.springframework.beans.factory.annotation.Autowired
    public VehiculoServiceImpl(VehiculoRepository vehiculoRepository) {
        this.vehiculoRepository = vehiculoRepository;
    }

    @Override
    public List<VehiculoDTO> findAll() {
        return vehiculoRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public VehiculoDTO findById(String id) {
        return toDTO(getVehiculoOrThrow(id));
    }

    @Override
    public VehiculoDTO save(VehiculoDTO dto) {
        if (vehiculoRepository.existsByPlaca(dto.getPlaca())) {
            throw new BusinessException("Ya existe un vehículo con la placa: " + dto.getPlaca());
        }
        return toDTO(vehiculoRepository.save(new Vehiculo(dto.getPlaca(), dto.getTipo(), dto.getCapacidadKg())));
    }

    @Override
    public VehiculoDTO update(String id, VehiculoDTO dto) {
        Vehiculo vehiculo = getVehiculoOrThrow(id);
        if (!vehiculo.getPlaca().equals(dto.getPlaca()) && vehiculoRepository.existsByPlaca(dto.getPlaca())) {
            throw new BusinessException("Ya existe un vehículo con la placa: " + dto.getPlaca());
        }
        vehiculo.setPlaca(dto.getPlaca());
        vehiculo.setTipo(dto.getTipo());
        vehiculo.setCapacidadKg(dto.getCapacidadKg());
        vehiculo.setDisponible(dto.isDisponible());
        return toDTO(vehiculoRepository.save(vehiculo));
    }

    @Override
    public void delete(String id) {
        vehiculoRepository.delete(getVehiculoOrThrow(id));
    }

    @Override
    public List<VehiculoDTO> findDisponibles() {
        return vehiculoRepository.findByDisponibleTrue().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<VehiculoDTO> findByTipo(TipoVehiculo tipo) {
        return vehiculoRepository.findByTipo(tipo).stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public VehiculoDTO cambiarDisponibilidad(String id, boolean disponible) {
        Vehiculo vehiculo = getVehiculoOrThrow(id);
        vehiculo.setDisponible(disponible);
        return toDTO(vehiculoRepository.save(vehiculo));
    }

    private Vehiculo getVehiculoOrThrow(String id) {
        return vehiculoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehiculo", id));
    }

    private VehiculoDTO toDTO(Vehiculo v) {
        VehiculoDTO dto = new VehiculoDTO();
        dto.setId(v.getId());
        dto.setPlaca(v.getPlaca());
        dto.setTipo(v.getTipo());
        dto.setCapacidadKg(v.getCapacidadKg());
        dto.setDisponible(v.isDisponible());
        return dto;
    }
}
