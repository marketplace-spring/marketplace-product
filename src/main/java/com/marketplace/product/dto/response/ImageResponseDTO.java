package com.marketplace.product.dto.response;

import lombok.Data;

@Data
public class ImageResponseDTO {
    private Long id;
    private String large;
    private String medium;
    private String small;
}
