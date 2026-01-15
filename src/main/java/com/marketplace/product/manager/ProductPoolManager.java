package com.marketplace.product.manager;

import com.marketplace.product.dto.request.ProductPoolAttributeCreateRequestDTO;
import com.marketplace.product.dto.request.ProductPoolCreateRequestDTO;
import com.marketplace.product.dto.request.ProductPoolSateUpdateRequestDTO;
import com.marketplace.product.dto.response.ImageResponseDTO;
import com.marketplace.product.dto.response.ProductPoolAttributeValueResponseDTO;
import com.marketplace.product.dto.response.ProductPoolColorResponseDTO;
import com.marketplace.product.dto.response.ProductPoolResponseDTO;
import com.marketplace.product.mapper.ImageMapper;
import com.marketplace.product.mapper.ProductPoolAttributeValueMapper;
import com.marketplace.product.mapper.ProductPoolColorMapper;
import com.marketplace.product.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProductPoolManager {

    private final ProductPoolService productPoolService;
    private final ImageUploadService imageUploadService;
    private final ImageService imageService;
    private final ImageMapper imageMapper;
    private final ProductPoolAttributeService productPoolAttributeService;
    private final ProductPoolAttributeValueMapper productPoolAttributeValueMapper;
    private final ProductPoolColorService productPoolColorService;
    private final ProductPoolColorMapper productPoolColorMapper;

    public ProductPoolResponseDTO create(ProductPoolCreateRequestDTO productPoolCreateRequestDTO) {
        return productPoolService.create(productPoolCreateRequestDTO);
    }

    public ProductPoolResponseDTO updateState(ProductPoolSateUpdateRequestDTO productPoolSateUpdateRequestDTO) {
        return productPoolService.updateState(productPoolSateUpdateRequestDTO);
    }

    public List<ProductPoolAttributeValueResponseDTO> createAttributes(Set<ProductPoolAttributeCreateRequestDTO> productPoolAttributeCreateRequestDTOS) {
        return productPoolAttributeService.create(productPoolAttributeCreateRequestDTOS)
                .stream()
                .map(productPoolAttributeValueMapper::convert)
                .toList();
    }

    public List<ProductPoolColorResponseDTO> createColors(Set<String> colors) {
        return colors
                .stream()
                .map(productPoolColorService::create)
                .map(productPoolColorMapper::convert)
                .toList();
    }

    public ProductPoolResponseDTO addImage(Long id, MultipartFile file) {
        if(!productPoolService.existsById(id)){
            throw new IllegalArgumentException("Product pool not found with ID: " + id);
        }

        ImageUploadService.Uploaded uploaded = imageUploadService.uploadMultiSize(file);
        ImageResponseDTO imageResponseDTO = imageService.create(imageMapper.convert(uploaded));
        return productPoolService.addImage(id, imageResponseDTO.getId());
    }

    public void updateRate(Long id, Float rate) {
        if(!productPoolService.existsById(id)){
            throw new IllegalArgumentException("Product pool not found with ID: " + id);
        }

        if (rate == null) {
            throw new IllegalArgumentException("Rate is null for Product ID: " + id);
        }

        productPoolService.updateRate(id, rate);
    }

    @Transactional
    public ProductPoolResponseDTO convertRevertFull(Long id) {
        return productPoolService.convertRevertFull(id);
    }
}
