package com.marketplace.product.repository;

import com.marketplace.product.entity.ProductPoolState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductPoolStateRepository extends JpaRepository<ProductPoolState, Short> {
}
