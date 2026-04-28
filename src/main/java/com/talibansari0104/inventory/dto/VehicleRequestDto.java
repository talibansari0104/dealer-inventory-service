package com.talibansari0104.inventory.dto;
import com.talibansari0104.inventory.entity.Status;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;
@Builder
@Data
public class VehicleRequestDto {

    @NotNull
    private UUID dealerId;

    @NotNull
    private String model;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal price;

    @NotNull
    private Status status;
}
