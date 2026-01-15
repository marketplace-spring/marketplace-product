package com.marketplace.product.enums;

import lombok.Getter;

@Getter
public enum MerchantStatusEnum {
    PENDING((short) 1), ACTIVE((short) 2);
    private final Short value;
    MerchantStatusEnum(Short value) {
        this.value = value;
    }
}
