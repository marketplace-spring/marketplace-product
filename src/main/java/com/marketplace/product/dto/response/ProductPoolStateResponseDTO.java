package com.marketplace.product.dto.response;

import com.marketplace.product.enums.ProductStateEnum;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;


@Data
public class ProductPoolStateResponseDTO {
    private Short id;

    @Enumerated(EnumType.STRING)
    private ProductStateEnum name;
}
