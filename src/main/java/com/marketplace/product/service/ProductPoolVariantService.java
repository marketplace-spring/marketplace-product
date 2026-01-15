package com.marketplace.product.service;

import com.marketplace.product.dto.request.ProductPoolVariantCreateRequestDTO;
import com.marketplace.product.dto.response.ProductPoolVariantResponseDTO;
import com.marketplace.product.entity.ProductPool;
import com.marketplace.product.entity.ProductPoolVariant;
import com.marketplace.product.mapper.ProductPoolVariantMapper;
import com.marketplace.product.repository.ProductPoolRepository;
import com.marketplace.product.repository.ProductPoolVariantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class ProductPoolVariantService {

    private final ProductPoolVariantRepository productPoolVariantRepository;
    private final ProductPoolRepository productPoolRepository;
    private final ProductPoolVariantMapper productPoolVariantMapper;
    private final ProductPoolVariantOptionService productPoolVariantOptionService;


    public ProductPoolVariantResponseDTO create(ProductPoolVariantCreateRequestDTO requestDTO) {
        ProductPoolVariant productPoolVariant = productPoolVariantMapper.convert(requestDTO);

        ProductPool productPool = productPoolRepository.findById(requestDTO.getProductPoolId())
                .orElseThrow(() -> new IllegalArgumentException("Product pool not found with ID: " + requestDTO.getProductPoolId()));
        productPoolVariant.setProductPool(productPool);

        if (requestDTO.getOption() != null) {

            productPoolVariant.setOptionValue(productPoolVariantOptionService.create(requestDTO.getOption()));
        }

        productPoolVariantRepository.save(productPoolVariant);
        return productPoolVariantMapper.convert(productPoolVariant);
    }
}
