package com.marketplace.product.dto.response;

import com.marketplace.product.enums.GenderTypeEnum;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class ProductPoolGenderResponseDTO {
    private Byte id;
    @Enumerated(EnumType.STRING)
    private GenderTypeEnum name;
}
