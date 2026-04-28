package com.talibansari0104.inventory.service;

import com.talibansari0104.inventory.dto.VehicleRequestDto;
import com.talibansari0104.inventory.dto.VehicleResponseDto;
import com.talibansari0104.inventory.dto.VehicleUpdateRequestDto;
import com.talibansari0104.inventory.entity.Status;
import com.talibansari0104.inventory.entity.SubscriptionType;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.UUID;

public interface VehicleService {
    VehicleResponseDto createVehicle(@Valid VehicleRequestDto request);

    VehicleResponseDto getVehicleById(UUID id);

    Page<VehicleResponseDto> getVehicles(
            String model,
            Status status,
            BigDecimal priceMin,
            BigDecimal priceMax,
            SubscriptionType subscription,
            int page,
            int size,
            String sortBy,
            String direction
    );
    VehicleResponseDto updateVehicle(UUID id, VehicleUpdateRequestDto request);

    void deleteVehicle(UUID id);
}
