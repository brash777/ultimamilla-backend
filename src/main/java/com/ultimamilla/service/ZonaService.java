package com.ultimamilla.service;

import com.ultimamilla.dto.ZonaDTO;

import java.util.List;

public interface ZonaService {

    List<ZonaDTO> findAll();

    ZonaDTO findById(String id);

    ZonaDTO save(ZonaDTO dto);

    ZonaDTO update(String id, ZonaDTO dto);

    void delete(String id);
}
