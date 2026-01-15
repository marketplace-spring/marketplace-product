package com.marketplace.product.repository;


import com.marketplace.product.entity.ProductPoolVariantOption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface ProductPoolVariantOptionRepository extends JpaRepository<ProductPoolVariantOption, Long> {
    Optional<ProductPoolVariantOption> findByName(String name);
}
