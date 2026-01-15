package com.marketplace.product.enums;

import lombok.Getter;

@Getter
public enum ProductStateEnum {
    PENDING((short) 1), ACTIVE((short) 2), REJECT((short) 3);
    private final Short value;
    ProductStateEnum(Short value) {
        this.value = value;
    }
}
