package com.talibansari0104.inventory.controller;

import com.talibansari0104.inventory.dto.ApiResponse;
import com.talibansari0104.inventory.dto.VehicleRequestDto;
import com.talibansari0104.inventory.dto.VehicleResponseDto;
import com.talibansari0104.inventory.dto.VehicleUpdateRequestDto;
import com.talibansari0104.inventory.entity.Status;
import com.talibansari0104.inventory.entity.SubscriptionType;
import com.talibansari0104.inventory.service.VehicleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RequiredArgsConstructor
@RequestMapping("/api/v1/vehicles")
@RestController
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    public ResponseEntity<ApiResponse<VehicleResponseDto>> createVehicle(
            @Valid @RequestBody VehicleRequestDto request
    ) {

        VehicleResponseDto response = vehicleService.createVehicle(request);

        ApiResponse<VehicleResponseDto> apiResponse = ApiResponse.<VehicleResponseDto>builder()
                .success(true)
                .message("Vehicle created successfully")
                .data(response)
                .build();

        return ResponseEntity.status(201).body(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<VehicleResponseDto>> getVehicle(
            @PathVariable UUID id
    ) {

        VehicleResponseDto vehicle = vehicleService.getVehicleById(id);

        ApiResponse<VehicleResponseDto> response = ApiResponse.<VehicleResponseDto>builder()
                .success(true)
                .message("Vehicle fetched successfully")
                .data(vehicle)
                .build();

        return ResponseEntity.ok(response);
    }



    @GetMapping
    public ResponseEntity<ApiResponse<?>> getVehicles(

            @RequestParam(required = false) String model,
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) BigDecimal priceMin,
            @RequestParam(required = false) BigDecimal priceMax,
            @RequestParam(required = false) SubscriptionType subscription,

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {

        Page<VehicleResponseDto> result = vehicleService.getVehicles(
                model, status, priceMin, priceMax, subscription,
                page, size, sortBy, direction
        );

        Map<String, Object> data = new HashMap<>();
        data.put("content", result.getContent());
        data.put("page", result.getNumber());
        data.put("size", result.getSize());
        data.put("totalElements", result.getTotalElements());
        data.put("totalPages", result.getTotalPages());

        ApiResponse<?> response = ApiResponse.builder()
                .success(true)
                .message("Vehicles fetched successfully")
                .data(data)
                .build();

        return ResponseEntity.ok(response);
    }



    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<VehicleResponseDto>> updateVehicle(
            @PathVariable UUID id,
            @RequestBody VehicleUpdateRequestDto request
    ) {

        VehicleResponseDto updated = vehicleService.updateVehicle(id, request);

        ApiResponse<VehicleResponseDto> response = ApiResponse.<VehicleResponseDto>builder()
                .success(true)
                .message("Vehicle updated successfully")
                .data(updated)
                .build();

        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteVehicle(@PathVariable UUID id) {

        vehicleService.deleteVehicle(id);

        ApiResponse<?> response = ApiResponse.builder()
                .success(true)
                .message("Vehicle deleted successfully")
                .data(null)
                .build();

        return ResponseEntity.ok(response);
    }

}
