package com.marketplace.product.entity;

import com.marketplace.product.enums.ProductStateEnum;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Entity
@Data
public class ProductPoolState {

    @Id
    private Short id;

    @Enumerated(EnumType.STRING)
    private ProductStateEnum name;
}
