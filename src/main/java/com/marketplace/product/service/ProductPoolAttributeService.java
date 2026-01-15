package com.marketplace.product.service;

import com.marketplace.product.dto.request.ProductPoolAttributeCreateRequestDTO;
import com.marketplace.product.entity.ProductPoolAttribute;
import com.marketplace.product.entity.ProductPoolAttributeValue;
import com.marketplace.product.repository.ProductPoolAttributeRepository;
import com.marketplace.product.repository.ProductPoolAttributeValueRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang.WordUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProductPoolAttributeService {

    private final ProductPoolAttributeRepository productPoolAttributeRepository;
    private final ProductPoolAttributeValueRepository productPoolAttributeValueRepository;

    public List<ProductPoolAttributeValue> create(Set<ProductPoolAttributeCreateRequestDTO> requestDTOs) {
        return requestDTOs.stream().map(this::create).toList();
    }

    public ProductPoolAttributeValue create(ProductPoolAttributeCreateRequestDTO requestDTO) {
        ProductPoolAttribute  productPoolAttribute =  createAttribute(requestDTO.getName());
        return createAttributeValue(requestDTO.getValue(), productPoolAttribute);
    }

    private ProductPoolAttribute createAttribute(String attribute) {
        String attributeName = WordUtils.capitalizeFully(attribute.toLowerCase(Locale.of("tr")))
                .replaceAll("\\s+", " ");
        ProductPoolAttribute existsAttribute = productPoolAttributeRepository.findByName(attributeName)
                .orElse(null);
        if (existsAttribute != null) {
            return  existsAttribute;
        }

        ProductPoolAttribute productPoolAttribute = new ProductPoolAttribute();
        productPoolAttribute.setName(attributeName);
        productPoolAttributeRepository.save(productPoolAttribute);
        return productPoolAttribute;
    }

    private ProductPoolAttributeValue createAttributeValue(String attributeValue, ProductPoolAttribute  productPoolAttribute) {
        String attributeValueName = WordUtils.capitalizeFully(attributeValue.toLowerCase(Locale.of("tr")))
                .replaceAll("\\s+", " ");
        ProductPoolAttributeValue existsAttributeValue = productPoolAttributeValueRepository.findByNameAndAttribute(attributeValueName, productPoolAttribute)
                .orElse(null);
        if (existsAttributeValue != null) {
            return  existsAttributeValue;
        }

        ProductPoolAttributeValue productPoolAttributeValue = new ProductPoolAttributeValue();
        productPoolAttributeValue.setName(attributeValueName);
        productPoolAttributeValue.setAttribute(productPoolAttribute);
        return productPoolAttributeValueRepository.save(productPoolAttributeValue);

    }
}
