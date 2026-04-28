package com.talibansari0104.inventory.dto;



import com.talibansari0104.inventory.entity.SubscriptionType;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class DealerResponseDto {

    private UUID id;
    private String name;
    private String email;
    private SubscriptionType subscriptionType;
}
