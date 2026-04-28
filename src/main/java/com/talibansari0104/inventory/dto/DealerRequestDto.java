package com.talibansari0104.inventory.dto;


import com.talibansari0104.inventory.entity.SubscriptionType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DealerRequestDto {

    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String email;

    @NotNull
    private SubscriptionType subscriptionType;
}
