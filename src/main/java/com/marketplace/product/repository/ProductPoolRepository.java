package com.marketplace.product.repository;

import com.marketplace.product.entity.ProductPool;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Stream;

@Repository
public interface ProductPoolRepository extends JpaRepository<ProductPool, Long> {

    @Query("SELECT p FROM ProductPool p")
    @Transactional(readOnly = true)
    Stream<ProductPool> streamAllProducts();

    @Modifying
    @Query("UPDATE ProductPool p SET p.rate = :rate WHERE p.id = :productId")
    void updateRate(@Param("productId") Long productId, @Param("rate") Float rate);
}
