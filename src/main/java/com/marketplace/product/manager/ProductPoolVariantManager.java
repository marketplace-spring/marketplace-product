package com.marketplace.product.manager;

import com.marketplace.product.dto.request.ProductPoolVariantCreateRequestDTO;
import com.marketplace.product.dto.request.ProductPoolVariantOptionCreateRequestDTO;
import com.marketplace.product.dto.response.ProductPoolVariantOptionValueResponseDTO;
import com.marketplace.product.dto.response.ProductPoolVariantResponseDTO;
import com.marketplace.product.mapper.ProductPoolVariantOptionValueMapper;
import com.marketplace.product.service.ProductPoolVariantOptionService;
import com.marketplace.product.service.ProductPoolVariantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProductPoolVariantManager {

    private final ProductPoolVariantService productPoolVariantService;
    private final ProductPoolVariantOptionService productPoolVariantOptionService;
    private final ProductPoolVariantOptionValueMapper productPoolVariantOptionValueMapper;

    public ProductPoolVariantResponseDTO create(ProductPoolVariantCreateRequestDTO requestDTO) {
        return productPoolVariantService.create(requestDTO);
    }

    public List<ProductPoolVariantOptionValueResponseDTO> createOptions(Set<ProductPoolVariantOptionCreateRequestDTO> productPoolVariantOptionCreateRequestDTOS) {
        return productPoolVariantOptionCreateRequestDTOS
                .stream()
                .map(productPoolVariantOptionService::create)
                .map(productPoolVariantOptionValueMapper::convert)
                .toList();
    }
}
