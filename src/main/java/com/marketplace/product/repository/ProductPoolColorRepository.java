package com.marketplace.product.repository;

import com.marketplace.product.entity.ProductPoolColor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductPoolColorRepository extends JpaRepository<ProductPoolColor, Short> {
    public Optional<ProductPoolColor> findByCode(String code);
}
