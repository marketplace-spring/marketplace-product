package com.marketplace.product.mapper;

import com.marketplace.product.dto.response.ProductPoolAttributeValueResponseDTO;
import com.marketplace.product.entity.ProductPoolAttributeValue;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class ProductPoolAttributeValueMapper {

    private final ProductPoolAttributeMapper attributeMapper;

    public ProductPoolAttributeValueMapper(@Lazy ProductPoolAttributeMapper attributeMapper){
        this.attributeMapper = attributeMapper;
    }

    public ProductPoolAttributeValueResponseDTO convert(ProductPoolAttributeValue attributeValue) {
        ProductPoolAttributeValueResponseDTO valueResponseDTO = convertWithEmptyAttribute(attributeValue);
        valueResponseDTO.setAttribute(attributeMapper.convertWithEmptyValues(attributeValue.getAttribute()));
        return valueResponseDTO;
    }

    public ProductPoolAttributeValueResponseDTO convertWithEmptyAttribute(ProductPoolAttributeValue attributeValue) {
        ProductPoolAttributeValueResponseDTO valueResponseDTO = new ProductPoolAttributeValueResponseDTO();
        valueResponseDTO.setId(attributeValue.getId());
        valueResponseDTO.setName(attributeValue.getName());
        return valueResponseDTO;
    }

}
