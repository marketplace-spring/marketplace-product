package com.marketplace.product.mapper;

import com.marketplace.product.dto.response.ProductPoolAttributeResponseDTO;
import com.marketplace.product.entity.ProductPoolAttribute;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class ProductPoolAttributeMapper {

    private final ProductPoolAttributeValueMapper valueMapper;

    public ProductPoolAttributeMapper(@Lazy ProductPoolAttributeValueMapper valueMapper){
        this.valueMapper = valueMapper;
    }

    public ProductPoolAttributeResponseDTO convert(ProductPoolAttribute attribute) {
        ProductPoolAttributeResponseDTO attributeResponseDTO = convertWithEmptyValues(attribute);
        attributeResponseDTO.setValues(attribute.getValues().stream().map(valueMapper::convertWithEmptyAttribute).toList());
        return attributeResponseDTO;
    }

    public ProductPoolAttributeResponseDTO convertWithEmptyValues(ProductPoolAttribute attribute) {
        ProductPoolAttributeResponseDTO attributeResponseDTO = new ProductPoolAttributeResponseDTO();
        attributeResponseDTO.setId(attribute.getId());
        attributeResponseDTO.setName(attribute.getName());
        return attributeResponseDTO;
    }

}
