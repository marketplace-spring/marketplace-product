package com.marketplace.product.mapper;

import com.marketplace.product.dto.response.ProductPoolColorResponseDTO;
import com.marketplace.product.entity.ProductPoolColor;
import org.springframework.stereotype.Service;

@Service
public class ProductPoolColorMapper {

    public ProductPoolColorResponseDTO convert(ProductPoolColor productPoolColor) {
        if (productPoolColor == null) {
            return null;
        }
        ProductPoolColorResponseDTO productPoolColorResponseDTO = new ProductPoolColorResponseDTO();
        productPoolColorResponseDTO.setId(productPoolColor.getId());
        productPoolColorResponseDTO.setName(productPoolColor.getName());
        productPoolColorResponseDTO.setCode(productPoolColor.getCode());
        return productPoolColorResponseDTO;
    }
}
