package com.marketplace.product.repository;

import com.marketplace.product.entity.ProductPoolAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductPoolAttributeRepository extends JpaRepository<ProductPoolAttribute, Long> {
    Optional<ProductPoolAttribute> findByName(String name);
}
