package com.marketplace.product.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class ProductPoolCreateRequestDTO {
    @NotNull
    @Size(min = 16, max = 1024)
    private String title;
    private String modelCode;
    private String description;
    @NotNull
    private Integer categoryId;
    private String color;
    private Byte genderId;
    @NotNull
    private Integer brandId;
    private Set<ProductPoolAttributeCreateRequestDTO> attributes;
}
