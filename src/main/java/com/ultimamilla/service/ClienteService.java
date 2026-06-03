package com.ultimamilla.service;

import com.ultimamilla.dto.ClienteDTO;

import java.util.List;

public interface ClienteService {

    List<ClienteDTO> findAll();

    ClienteDTO findById(String id);

    ClienteDTO save(ClienteDTO dto);

    ClienteDTO update(String id, ClienteDTO dto);

    void delete(String id);

    ClienteDTO findByEmail(String email);
}
