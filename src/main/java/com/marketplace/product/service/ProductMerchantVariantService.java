package com.marketplace.product.service;

import com.marketplace.product.dto.request.ProductMerchantVariantCreateRequestDTO;
import com.marketplace.product.dto.response.ProductMerchantVariantResponseDTO;
import com.marketplace.product.entity.Merchant;
import com.marketplace.product.entity.ProductMerchantVariant;
import com.marketplace.product.entity.ProductPoolVariant;
import com.marketplace.product.mapper.ProductMerchantVariantMapper;
import com.marketplace.product.repository.MerchantRepository;
import com.marketplace.product.repository.ProductMerchantVariantRepository;
import com.marketplace.product.repository.ProductPoolVariantRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ProductMerchantVariantService {

    private final ProductMerchantVariantRepository productMerchantVariantRepository;
    private final ProductMerchantVariantMapper productMerchantVariantMapper;
    private final MerchantRepository merchantRepository;
    private final ProductPoolVariantRepository productPoolVariantRepository;

    public ProductMerchantVariantService(
            ProductMerchantVariantRepository productMerchantVariantRepository,
            ProductMerchantVariantMapper productMerchantVariantMapper,
            MerchantRepository merchantRepository,
            ProductPoolVariantRepository productPoolVariantRepository
    ) {
        this.productMerchantVariantRepository = productMerchantVariantRepository;
        this.productMerchantVariantMapper = productMerchantVariantMapper;
        this.merchantRepository = merchantRepository;
        this.productPoolVariantRepository = productPoolVariantRepository;
    }

    public ProductMerchantVariantResponseDTO create(ProductMerchantVariantCreateRequestDTO requestDTO) {
        ProductMerchantVariant productMerchantVariant = productMerchantVariantMapper.convert(requestDTO);
        Merchant merchant = merchantRepository.findById(requestDTO.getMerchantId())
                .orElseThrow(()-> new EntityNotFoundException("Merchant not found with ID: " + requestDTO.getMerchantId()));
        ProductPoolVariant productPoolVariant = productPoolVariantRepository.findById(requestDTO.getProductPoolVariantId())
                        .orElseThrow(()-> new EntityNotFoundException("Product pool variant not found with ID: " + requestDTO.getProductPoolVariantId()));

        productMerchantVariant.setMerchant(merchant);
        productMerchantVariant.setProductPoolVariant(productPoolVariant);
        productMerchantVariantRepository.save(productMerchantVariant);

        return productMerchantVariantMapper.convert(productMerchantVariant);
    }
}
