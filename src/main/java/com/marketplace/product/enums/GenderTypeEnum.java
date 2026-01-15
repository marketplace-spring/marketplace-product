package com.marketplace.product.enums;

import lombok.Getter;

@Getter
public enum GenderTypeEnum {
    WOMAN((byte) 1), MAN((byte) 2), CHILD((byte) 3);
    private final Byte value;
    GenderTypeEnum(Byte value) {
        this.value = value;
    }
}