package com.marketplace.product.repository;

import com.marketplace.product.entity.ProductPoolVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductPoolVariantRepository extends JpaRepository<ProductPoolVariant, Long> {
}
