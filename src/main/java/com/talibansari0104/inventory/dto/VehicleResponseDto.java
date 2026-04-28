package com.talibansari0104.inventory.dto;
import com.talibansari0104.inventory.entity.Status;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
public class VehicleResponseDto {

    private UUID id;
    private UUID dealerId;
    private String model;
    private BigDecimal price;
    private Status status;
}
