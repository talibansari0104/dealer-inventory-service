package com.talibansari0104.inventory.dto;

import com.talibansari0104.inventory.entity.Status;
import jakarta.validation.constraints.DecimalMin;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class VehicleUpdateRequestDto{

    private UUID dealerId;

    private String model;

    @DecimalMin("0.0")
    private BigDecimal price;

    private Status status;
}
