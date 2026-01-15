package com.marketplace.product.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MerchantUpdateRequestDTO {

    @NotNull(message = "Merchant ID cannot be null for update")
    private Long id;

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotBlank(message = "Official name cannot be blank")
    private String officialName;

    @NotBlank(message = "Address ID cannot be blank")
    @Size(min = 8, max = 1024)
    private String address;

    @NotBlank(message = "Status ID cannot be blank")
    private String status;
}

