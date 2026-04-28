package com.talibansari0104.inventory.service.impl;

import com.talibansari0104.inventory.dto.DealerRequestDto;
import com.talibansari0104.inventory.dto.DealerResponseDto;
import com.talibansari0104.inventory.dto.DealerUpdateRequestDto;
import com.talibansari0104.inventory.entity.Dealer;
import com.talibansari0104.inventory.entity.SubscriptionType;
import com.talibansari0104.inventory.exception.ResourceAlreadyExistsException;
import com.talibansari0104.inventory.exception.ResourceNotFoundException;
import com.talibansari0104.inventory.repository.DealerRepository;
import com.talibansari0104.inventory.service.DealerService;
import com.talibansari0104.inventory.utility.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DealerServiceImpl implements DealerService {

    private final DealerRepository dealerRepository;
    @Override
    public DealerResponseDto createDealer(DealerRequestDto request) {
        String tenantId = TenantContext.getTenant();
        if (dealerRepository.existsByEmail(request.getEmail())) {
            throw new ResourceAlreadyExistsException("Dealer already exists");
        }

        Dealer dealer = Dealer.builder()
                .tenantId(tenantId)
                .name(request.getName())
                .email(request.getEmail())
                .subscriptionType(request.getSubscriptionType())
                .build();

        Dealer saved = dealerRepository.save(dealer);

        return DealerResponseDto.builder()
                .id(saved.getId())
                .name(saved.getName())
                .email(saved.getEmail())
                .subscriptionType(saved.getSubscriptionType())
                .build();
    }

    @Override
    public DealerResponseDto getDealerById(UUID id) {
        String tenantId = TenantContext.getTenant();

        Dealer dealer = dealerRepository.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));

        return DealerResponseDto.builder()
                .id(dealer.getId())
                .name(dealer.getName())
                .email(dealer.getEmail())
                .subscriptionType(dealer.getSubscriptionType())
                .build();
    }

    @Override
    public Page<DealerResponseDto> getAllDealers(int page, int size, String sortBy, String direction) {
        String tenantId = TenantContext.getTenant();

        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Dealer> dealersPage = dealerRepository.findAllByTenantId(tenantId, pageable);

        return dealersPage.map(dealer ->
                DealerResponseDto.builder()
                        .id(dealer.getId())
                        .name(dealer.getName())
                        .email(dealer.getEmail())
                        .subscriptionType(dealer.getSubscriptionType())
                        .build()
        );
    }

    public DealerResponseDto updateDealer(UUID id, DealerUpdateRequestDto request) {

        String tenantId = TenantContext.getTenant();

        Dealer dealer = dealerRepository.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));

        // Partial update logic
        if (request.getName() != null) {
            dealer.setName(request.getName());
        }

        if (request.getEmail() != null) {
            dealer.setEmail(request.getEmail());
        }

        if (request.getSubscriptionType() != null) {
            dealer.setSubscriptionType(request.getSubscriptionType());
        }

        Dealer updated = dealerRepository.save(dealer);

        return DealerResponseDto.builder()
                .id(updated.getId())
                .name(updated.getName())
                .email(updated.getEmail())
                .subscriptionType(updated.getSubscriptionType())
                .build();
    }

    @Override
    public void deleteDealer(UUID id) {
        String tenantId = TenantContext.getTenant();

        Dealer dealer = dealerRepository.findByIdAndTenantId(id, tenantId)
                .orElseThrow(() -> new ResourceNotFoundException("Dealer not found"));

        dealerRepository.delete(dealer);
    }

    @Override
    public Map<String, Long> getDealerCountBySubscription() {

        List<Object[]> result = dealerRepository.countBySubscription();

        Map<String, Long> response = new HashMap<>();

        // default values (important)
        response.put("BASIC", 0L);
        response.put("PREMIUM", 0L);

        for (Object[] row : result) {
            SubscriptionType type = (SubscriptionType) row[0];
            Long count = (Long) row[1];

            response.put(type.name(), count);
        }

        return response;
    }
}
