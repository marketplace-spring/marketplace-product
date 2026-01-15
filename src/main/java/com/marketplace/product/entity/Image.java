package com.marketplace.product.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;

@Entity
@Data
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 256)
    private String large;

    @Column(length = 256)
    private String medium;

    @Column(length = 256)
    private String small;

    @CreationTimestamp
    private OffsetDateTime createdAt;
    private OffsetDateTime deletedAt;
}