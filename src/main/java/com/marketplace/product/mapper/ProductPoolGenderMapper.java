package com.marketplace.product.mapper;

import com.marketplace.product.dto.response.ProductPoolGenderResponseDTO;
import com.marketplace.product.entity.ProductPoolGender;
import org.springframework.stereotype.Service;

@Service
public class ProductPoolGenderMapper {

    public ProductPoolGenderResponseDTO convert(ProductPoolGender productPoolGender) {
        if (productPoolGender == null) {
            return null;
        }
        ProductPoolGenderResponseDTO productPoolGenderResponseDTO = new ProductPoolGenderResponseDTO();
        productPoolGenderResponseDTO.setId(productPoolGender.getId());
        productPoolGenderResponseDTO.setName(productPoolGender.getName());
        return productPoolGenderResponseDTO;
    }
}
