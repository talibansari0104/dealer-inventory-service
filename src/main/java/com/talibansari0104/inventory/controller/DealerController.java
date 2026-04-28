package com.talibansari0104.inventory.controller;


import com.talibansari0104.inventory.dto.ApiResponse;
import com.talibansari0104.inventory.dto.DealerRequestDto;
import com.talibansari0104.inventory.dto.DealerResponseDto;
import com.talibansari0104.inventory.dto.DealerUpdateRequestDto;
import com.talibansari0104.inventory.service.DealerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/dealers")
public class DealerController {

    private final DealerService dealerService;
    @PostMapping
    public ResponseEntity<ApiResponse<DealerResponseDto>> createDealer(@Valid @RequestBody DealerRequestDto dealerRequestDto){

        DealerResponseDto response = dealerService.createDealer(dealerRequestDto);
        ApiResponse<DealerResponseDto> apiResponse = ApiResponse.<DealerResponseDto>builder()
                .success(true)
                .data(response)
                .message("Dealer created successfully")
                .build();

        return ResponseEntity.status(201).body(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DealerResponseDto>> getDealer(@PathVariable UUID id) {
        DealerResponseDto dealer = dealerService.getDealerById(id);
        ApiResponse<DealerResponseDto> response = ApiResponse.<DealerResponseDto>builder()
                .success(true)
                .message("Dealer fetched successfully")
                .data(dealer)
                .build();

        return ResponseEntity.ok(response);
    }


    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllDealers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {

        Page<DealerResponseDto> dealersPage =
                dealerService.getAllDealers(page, size, sortBy, direction);

        Map<String, Object> responseData = new HashMap<>();
        responseData.put("content", dealersPage.getContent());
        responseData.put("page", dealersPage.getNumber());
        responseData.put("size", dealersPage.getSize());
        responseData.put("totalElements", dealersPage.getTotalElements());
        responseData.put("totalPages", dealersPage.getTotalPages());

        ApiResponse<?> response = ApiResponse.builder()
                .success(true)
                .message("Dealers fetched successfully")
                .data(responseData)
                .build();

        return ResponseEntity.ok(response);
    }



    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<DealerResponseDto>> updateDealer(
            @PathVariable UUID id,
            @RequestBody DealerUpdateRequestDto request
    ) {

        DealerResponseDto updatedDealer = dealerService.updateDealer(id, request);

        ApiResponse<DealerResponseDto> response = ApiResponse.<DealerResponseDto>builder()
                .success(true)
                .message("Dealer updated successfully")
                .data(updatedDealer)
                .build();

        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> deleteDealer(@PathVariable UUID id) {

        dealerService.deleteDealer(id);

        ApiResponse<?> response = ApiResponse.builder()
                .success(true)
                .message("Dealer deleted successfully")
                .data(null)
                .build();

        return ResponseEntity.ok(response);
    }


}
