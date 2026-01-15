package com.marketplace.product.dto.response;

import com.marketplace.product.enums.MerchantStatusEnum;
import lombok.Data;

@Data
public class MerchantResponseDTO {
    private Long id;
    private String name;
    private String officialName;
    private String email;
    private Float rate;
    private MerchantStatusEnum status;
    private String address;
    private ImageResponseDTO logoImage;
}
