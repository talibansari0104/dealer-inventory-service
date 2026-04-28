package com.talibansari0104.inventory.service;

import com.talibansari0104.inventory.dto.DealerRequestDto;
import com.talibansari0104.inventory.dto.DealerResponseDto;
import com.talibansari0104.inventory.dto.DealerUpdateRequestDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public interface DealerService {
    DealerResponseDto createDealer(@Valid DealerRequestDto dealerRequestDto);

    DealerResponseDto getDealerById(UUID id);

    Page<DealerResponseDto> getAllDealers(int page, int size, String sortBy, String direction);

    DealerResponseDto updateDealer(UUID id, DealerUpdateRequestDto request);

    void deleteDealer(UUID id);

    Map<String, Long> getDealerCountBySubscription();
}
