package com.marketplace.product.repository;


import com.marketplace.product.entity.ProductPoolVariantOption;
import com.marketplace.product.entity.ProductPoolVariantOptionValue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductPoolVariantOptionValueRepository extends JpaRepository<ProductPoolVariantOptionValue, Long> {
    Optional<ProductPoolVariantOptionValue> findByNameAndOption(String name, ProductPoolVariantOption option);
}
