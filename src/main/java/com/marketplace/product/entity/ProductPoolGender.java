package com.marketplace.product.entity;

import com.marketplace.product.enums.GenderTypeEnum;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class ProductPoolGender {

    @Id
    private Byte id;

    @Enumerated(EnumType.STRING)
    private GenderTypeEnum name;
}
