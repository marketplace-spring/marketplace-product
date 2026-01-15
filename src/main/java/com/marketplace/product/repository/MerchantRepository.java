package com.marketplace.product.repository;

import com.marketplace.product.entity.Merchant;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant, Long> {

    public Optional<Merchant> findFirstByName(final String name);

    @Query("SELECT m FROM Merchant m ORDER BY m.id ASC")
    List<Merchant> getTopList(Pageable pageable);

    @Modifying
    @Query("UPDATE Merchant m SET m.rate = :rate WHERE m.id = :merchantId")
    void updateRate(@Param("merchantId") Long merchantId, @Param("rate") Float rate);
}
