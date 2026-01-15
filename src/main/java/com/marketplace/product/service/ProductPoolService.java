package com.marketplace.product.service;

import com.marketplace.product.dto.request.ProductPoolCreateRequestDTO;
import com.marketplace.product.dto.request.ProductPoolSateUpdateRequestDTO;
import com.marketplace.product.dto.response.ProductPoolResponseDTO;
import com.marketplace.product.entity.*;
import com.marketplace.product.enums.ProductStateEnum;
import com.marketplace.product.helper.UrlHelper;
import com.marketplace.product.mapper.ProductPoolMapper;
import com.marketplace.product.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;


@Service
@RequiredArgsConstructor
public class ProductPoolService {

    private final ProductPoolRepository productPoolRepository;
    private final ProductPoolMapper productPoolMapper;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final ProductPoolStateRepository productPoolStateRepository;
    private final ImageRepository imageRepository;
    private final ProductPoolColorService productPoolColorService;
    private final ProductPoolAttributeService productPoolAttributeService;

    public ProductPoolResponseDTO create(ProductPoolCreateRequestDTO productPoolCreateRequestDTO){
        ProductPool productPool = productPoolMapper.convert(productPoolCreateRequestDTO);
        Category category = categoryRepository.findById(productPoolCreateRequestDTO.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        Brand brand = brandRepository.findById(productPoolCreateRequestDTO.getBrandId())
                .orElseThrow(() -> new IllegalArgumentException("Brand not found"));
        ProductPoolState state = productPoolStateRepository.findById(ProductStateEnum.PENDING.getValue())
                .orElseThrow(()-> new IllegalArgumentException("State not found"));
        ProductPoolColor color = null;
        if(StringUtils.hasText(productPoolCreateRequestDTO.getColor())){
            color = productPoolColorService.create(productPoolCreateRequestDTO.getColor());
        }

        productPool.setSlug("");
        productPool.setCategory(category);
        productPool.setBrand(brand);
        productPool.setColor(color);
        productPool.setState(state);

        productPool.setAttributeValues(productPoolAttributeService.create(productPoolCreateRequestDTO.getAttributes()));
        this.productPoolRepository.save(productPool);
        productPool.setSlug(UrlHelper.toSlug(productPool.getTitle(), productPool.getId().toString()));
        this.productPoolRepository.save(productPool);


        return productPoolMapper.convert(productPool);
    }

    @Transactional
    public ProductPoolResponseDTO updateState(ProductPoolSateUpdateRequestDTO productPoolSateUpdateRequestDTO) {
        ProductPool productPool = productPoolRepository.findById(productPoolSateUpdateRequestDTO.getId())
                .orElseThrow(() -> new IllegalArgumentException("Product pool not found with ID: " + productPoolSateUpdateRequestDTO.getId()));
        ProductPoolState state = productPoolStateRepository.findById(productPoolSateUpdateRequestDTO.getState().getValue())
                .orElseThrow(()-> new IllegalArgumentException("State not found"));

        productPool.setState(state);

        this.productPoolRepository.save(productPool);
        return productPoolMapper.convert(productPool);
    }

    public boolean existsById(Long id) {
        return productPoolRepository.existsById(id);
    }

    @Transactional
    public void updateRate(Long id, Float rate) {
        productPoolRepository.updateRate(id, rate);
    }

    @Transactional
    public ProductPoolResponseDTO addImage(Long id, Long imageId) {
        ProductPool productPool = productPoolRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product pool not found with ID: " + id));
        Image image = imageRepository.findById(imageId)
                .orElseThrow(() -> new IllegalArgumentException("Image not found with ID: " + imageId));

        productPool.getImages().add(image);
        productPoolRepository.save(productPool);
        return productPoolMapper.convert(productPool);
    }

    @Transactional(readOnly = true)
    public ProductPoolResponseDTO convertRevertFull(Long id) {
        ProductPool productPool = productPoolRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product pool not found with ID: " + id));
        return this.convertRevertFull(productPool);
    }

    @Transactional(readOnly = true)
    public ProductPoolResponseDTO convertRevertFull(ProductPool productPool) {
        return productPoolMapper.convertReverseDeep(productPool);
    }
}
