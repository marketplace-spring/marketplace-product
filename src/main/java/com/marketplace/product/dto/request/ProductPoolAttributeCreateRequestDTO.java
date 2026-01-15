package com.marketplace.product.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductPoolAttributeCreateRequestDTO {

    @NotBlank
    String name;
    @NotBlank
    String value;
}
