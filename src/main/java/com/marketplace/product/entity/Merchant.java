package com.marketplace.product.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;

@Entity
@Data
public class Merchant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 1024)
    private String name;
    @Column(length = 1024)
    private String officialName;
    @Column(length = 1024)
    private String email;
    private Float rate;

    @Column(length = 1024)
    private String address;

    @OneToOne
    private Image logoImage;

    @ManyToOne
    private MerchantStatus status;

    @CreationTimestamp
    private OffsetDateTime createdAt;
    @UpdateTimestamp
    private OffsetDateTime updatedAt;
}