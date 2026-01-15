package com.marketplace.product.repository;

import com.marketplace.product.entity.MerchantStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MerchantStatusRepository extends JpaRepository<MerchantStatus, Short> {
    Optional<MerchantStatus> findByName(String name);
}
