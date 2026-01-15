package com.marketplace.product.repository;

import com.marketplace.product.entity.ProductPoolGender;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductPoolGenderRepository extends JpaRepository<ProductPoolGender, Byte> {

}
