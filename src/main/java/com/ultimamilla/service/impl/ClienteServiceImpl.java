package com.ultimamilla.service.impl;

import com.ultimamilla.dto.ClienteDTO;
import com.ultimamilla.exception.BusinessException;
import com.ultimamilla.exception.ResourceNotFoundException;
import com.ultimamilla.model.Cliente;
import com.ultimamilla.repository.ClienteRepository;
import com.ultimamilla.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    @Override
    public List<ClienteDTO> findAll() {
        return clienteRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public ClienteDTO findById(String id) {
        return toDTO(getClienteOrThrow(id));
    }

    @Override
    public ClienteDTO save(ClienteDTO dto) {
        if (clienteRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Ya existe un cliente con el email: " + dto.getEmail());
        }
        Cliente cliente = new Cliente(dto.getNombre(), dto.getEmail(), dto.getTelefono(), dto.getDireccionDefault());
        return toDTO(clienteRepository.save(cliente));
    }

    @Override
    public ClienteDTO update(String id, ClienteDTO dto) {
        Cliente cliente = getClienteOrThrow(id);
        if (!cliente.getEmail().equals(dto.getEmail()) && clienteRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Ya existe un cliente con el email: " + dto.getEmail());
        }
        cliente.setNombre(dto.getNombre());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefono(dto.getTelefono());
        cliente.setDireccionDefault(dto.getDireccionDefault());
        return toDTO(clienteRepository.save(cliente));
    }

    @Override
    public void delete(String id) {
        clienteRepository.delete(getClienteOrThrow(id));
    }

    @Override
    public ClienteDTO findByEmail(String email) {
        return clienteRepository.findByEmail(email)
                .map(this::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "email", email));
    }

    private Cliente getClienteOrThrow(String id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", id));
    }

    private ClienteDTO toDTO(Cliente c) {
        return new ClienteDTO(c.getId(), c.getNombre(), c.getEmail(), c.getTelefono(), c.getDireccionDefault());
    }
}
