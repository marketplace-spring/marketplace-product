package com.marketplace.product.repository;

import com.marketplace.product.entity.ProductMerchantVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductMerchantVariantRepository extends JpaRepository<ProductMerchantVariant, Long> {
}
