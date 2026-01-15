package com.marketplace.product.manager;

import com.marketplace.product.dto.request.ProductMerchantVariantCreateRequestDTO;
import com.marketplace.product.dto.response.ProductMerchantVariantResponseDTO;
import com.marketplace.product.service.ProductMerchantVariantService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductMerchantVariantManager {

    private final ProductMerchantVariantService productMerchantVariantService;

    public ProductMerchantVariantManager(
            ProductMerchantVariantService productMerchantVariantService
    ) {
        this.productMerchantVariantService = productMerchantVariantService;
    }

    @Transactional
    public ProductMerchantVariantResponseDTO create(ProductMerchantVariantCreateRequestDTO requestDTO) {
        return productMerchantVariantService.create(requestDTO);
    }
}
