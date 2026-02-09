package com.example.asik4.model.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleDTO {
    private Long id;
    private String brand;
    private String model;
    private Integer year;
    private BigDecimal price;
}
