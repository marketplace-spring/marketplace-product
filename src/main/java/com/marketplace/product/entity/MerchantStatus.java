package com.marketplace.product.entity;

import com.marketplace.product.enums.MerchantStatusEnum;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class MerchantStatus {

    public enum Status {
        PENDING((short) 1), ACTIVE((short) 2);
        private final Short value;
        Status(Short value) {
            this.value = value;
        }

        public Short getValue() {
            return value;
        }
    }

    @Id
    private Short id;

    @Enumerated(EnumType.STRING)
    private MerchantStatusEnum name;
}
