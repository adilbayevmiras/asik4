package com.example.asik4.service;

import com.example.asik4.model.dto.VehicleDTO;

import java.util.List;

public interface VehicleService {
    VehicleDTO create(VehicleDTO dto);
    VehicleDTO getById(Long id);
    List<VehicleDTO> getAll();
    VehicleDTO update(Long id, VehicleDTO dto);
    void delete(Long id);
}
