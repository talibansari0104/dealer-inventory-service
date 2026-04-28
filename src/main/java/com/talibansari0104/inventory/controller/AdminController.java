package com.talibansari0104.inventory.controller;

import com.talibansari0104.inventory.dto.ApiResponse;
import com.talibansari0104.inventory.service.DealerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final DealerService dealerService;

    @GetMapping("/dealers/countBySubscription")
    @PreAuthorize("hasRole('GLOBAL_ADMIN')")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getCounts() {
        System.out.println("🔥 CONTROLLER HIT");

        Map<String, Long> counts = dealerService.getDealerCountBySubscription();

        ApiResponse<Map<String, Long>> response = ApiResponse.<Map<String, Long>>builder()
                .success(true)
                .message("Dealer count fetched successfully")
                .data(counts)
                .build();
        return ResponseEntity.ok(response);
    }
}
