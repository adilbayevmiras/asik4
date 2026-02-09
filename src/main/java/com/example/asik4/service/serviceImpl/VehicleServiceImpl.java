package com.example.asik4.service.serviceImpl;

import com.example.asik4.model.dto.VehicleDTO;
import com.example.asik4.model.entity.Vehicle;
import com.example.asik4.repository.VehicleRepository;
import com.example.asik4.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    @Override
    public VehicleDTO create(VehicleDTO dto) {
        Vehicle saved = vehicleRepository.save(toEntity(dto));
        return toDto(saved);
    }

    @Override
    public VehicleDTO getById(Long id) {
        Vehicle v = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicle not found: " + id));
        return toDto(v);
    }

    @Override
    public List<VehicleDTO> getAll() {
        return vehicleRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public VehicleDTO update(Long id, VehicleDTO dto) {
        Vehicle v = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicle not found: " + id));

        v.setBrand(dto.getBrand());
        v.setModel(dto.getModel());
        v.setYear(dto.getYear());
        v.setPrice(dto.getPrice());

        return toDto(vehicleRepository.save(v));
    }

    @Override
    public void delete(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehicle not found: " + id);
        }
        vehicleRepository.deleteById(id);
    }

    private VehicleDTO toDto(Vehicle v) {
        return VehicleDTO.builder()
                .id(v.getId())
                .brand(v.getBrand())
                .model(v.getModel())
                .year(v.getYear())
                .price(v.getPrice())
                .build();
    }

    private Vehicle toEntity(VehicleDTO dto) {
        return Vehicle.builder()
                .id(dto.getId())
                .brand(dto.getBrand())
                .model(dto.getModel())
                .year(dto.getYear())
                .price(dto.getPrice())
                .build();
    }
}
