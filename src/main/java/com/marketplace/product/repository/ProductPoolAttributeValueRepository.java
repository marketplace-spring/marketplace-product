package com.marketplace.product.repository;

import com.marketplace.product.entity.ProductPoolAttribute;
import com.marketplace.product.entity.ProductPoolAttributeValue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductPoolAttributeValueRepository extends JpaRepository<ProductPoolAttributeValue, Long> {
    Optional<ProductPoolAttributeValue> findByNameAndAttribute(String name, ProductPoolAttribute attribute);
}
