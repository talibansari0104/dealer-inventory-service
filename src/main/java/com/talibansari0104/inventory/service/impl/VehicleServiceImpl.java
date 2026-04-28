package com.talibansari0104.inventory.service.impl;

import com.talibansari0104.inventory.dto.VehicleRequestDto;
import com.talibansari0104.inventory.dto.VehicleResponseDto;
import com.talibansari0104.inventory.dto.VehicleUpdateRequestDto;
import com.talibansari0104.inventory.entity.Dealer;
import com.talibansari0104.inventory.entity.Status;
import com.talibansari0104.inventory.entity.SubscriptionType;
import com.talibansari0104.inventory.entity.Vehicle;
import com.talibansari0104.inventory.exception.ResourceNotFoundException;
import com.talibansari0104.inventory.repository.DealerRepository;
import com.talibansari0104.inventory.repository.VehicleRepository;
import com.talibansari0104.inventory.service.VehicleService;
import com.talibansari0104.inventory.utility.TenantContext;
import com.talibansari0104.inventory.utility.VehicleSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {


    private final VehicleRepository vehicleRepository;
    private final DealerRepository dealerRepository;
    @Override
    public VehicleResponseDto createVehicle(VehicleRequestDto request) {
        String tenantId = TenantContext.getTenant();

        // Validate dealer exists in same tenant
        Dealer dealer = dealerRepository
                .findByIdAndTenantId(request.getDealerId(), tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));

        Vehicle vehicle = Vehicle.builder()
                .tenantId(tenantId)
                .dealerId(dealer.getId())
                .model(request.getModel())
                .price(request.getPrice())
                .status(request.getStatus())
                .build();

        Vehicle saved = vehicleRepository.save(vehicle);

        return VehicleResponseDto.builder()
                .id(saved.getId())
                .dealerId(saved.getDealerId())
                .model(saved.getModel())
                .price(saved.getPrice())
                .status(saved.getStatus())
                .build();
    }

    @Override
    public VehicleResponseDto getVehicleById(UUID id) {
        String tenantId = TenantContext.getTenant();

        Vehicle vehicle = vehicleRepository
                .findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));

        return VehicleResponseDto.builder()
                .id(vehicle.getId())
                .dealerId(vehicle.getDealerId())
                .model(vehicle.getModel())
                .price(vehicle.getPrice())
                .status(vehicle.getStatus())
                .build();
    }

    @Override
    public Page<VehicleResponseDto> getVehicles(
            String model,
            Status status,
            BigDecimal priceMin,
            BigDecimal priceMax,
            SubscriptionType subscription,
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        String tenantId = TenantContext.getTenant();

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Specification<Vehicle> spec = VehicleSpecification.filter(
                tenantId, model, status, priceMin, priceMax, subscription
        );

        Page<Vehicle> vehicles = vehicleRepository.findAll(spec, pageable);

        return vehicles.map(v ->
                VehicleResponseDto.builder()
                        .id(v.getId())
                        .dealerId(v.getDealerId())
                        .model(v.getModel())
                        .price(v.getPrice())
                        .status(v.getStatus())
                        .build()
        );
    }

    @Override
    public VehicleResponseDto updateVehicle(UUID id, VehicleUpdateRequestDto request) {

        String tenantId = TenantContext.getTenant();

        Vehicle vehicle = vehicleRepository
                .findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));

        // 🔥 If dealerId is being updated → validate same tenant
        if (request.getDealerId() != null) {
            Dealer dealer = dealerRepository
                    .findByIdAndTenantId(request.getDealerId(), tenantId)
                    .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));

            vehicle.setDealerId(dealer.getId());
        }

        // Partial updates
        if (request.getModel() != null) {
            vehicle.setModel(request.getModel());
        }

        if (request.getPrice() != null) {
            vehicle.setPrice(request.getPrice());
        }

        if (request.getStatus() != null) {
            vehicle.setStatus(request.getStatus());
        }

        Vehicle updated = vehicleRepository.save(vehicle);

        return VehicleResponseDto.builder()
                .id(updated.getId())
                .dealerId(updated.getDealerId())
                .model(updated.getModel())
                .price(updated.getPrice())
                .status(updated.getStatus())
                .build();
    }

    @Override
    public void deleteVehicle(UUID id) {

        String tenantId = TenantContext.getTenant();

        Vehicle vehicle = vehicleRepository
                .findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));

        vehicleRepository.delete(vehicle);
    }
}
