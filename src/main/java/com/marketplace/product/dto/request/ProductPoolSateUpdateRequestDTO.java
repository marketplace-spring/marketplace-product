package com.marketplace.product.dto.request;

import com.marketplace.product.enums.ProductStateEnum;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductPoolSateUpdateRequestDTO {

    @NotNull
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    private ProductStateEnum state;
}
