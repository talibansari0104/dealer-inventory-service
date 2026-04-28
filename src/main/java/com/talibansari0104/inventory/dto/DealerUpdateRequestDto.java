package com.talibansari0104.inventory.dto;


import com.talibansari0104.inventory.entity.SubscriptionType;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class DealerUpdateRequestDto {

    private String name;

    @Email
    private String email;

    private SubscriptionType subscriptionType;
}
