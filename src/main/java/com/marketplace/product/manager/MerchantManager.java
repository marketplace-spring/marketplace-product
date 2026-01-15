package com.marketplace.product.manager;

import com.marketplace.product.dto.request.MerchantCreateRequestDTO;
import com.marketplace.product.dto.request.MerchantUpdateRequestDTO;
import com.marketplace.product.dto.response.ImageResponseDTO;
import com.marketplace.product.dto.response.MerchantResponseDTO;
import com.marketplace.product.mapper.ImageMapper;
import com.marketplace.product.service.ImageService;
import com.marketplace.product.service.ImageUploadService;
import com.marketplace.product.service.MerchantService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class MerchantManager {

    private final MerchantService merchantService;
    private final ImageService imageService;
    private final ImageUploadService imageUploadService;
    private final ImageMapper imageMapper;

    MerchantManager(
            MerchantService merchantService,
            ImageService imageService,
            ImageUploadService imageUploadService,
            ImageMapper imageMapper
            ) {
        this.merchantService = merchantService;
        this.imageService = imageService;
        this.imageUploadService = imageUploadService;
        this.imageMapper = imageMapper;
    }

    public List<MerchantResponseDTO> getTopList() {
        return this.merchantService.getTopList(100, 0);
    }

    public MerchantResponseDTO create(MerchantCreateRequestDTO merchantCreateRequestDTO) {
        return merchantService.create(merchantCreateRequestDTO);
    }

    public MerchantResponseDTO update(MerchantUpdateRequestDTO merchantUpdateRequestDTO) {
        return merchantService.update(merchantUpdateRequestDTO);
    }

    public MerchantResponseDTO addImage(Long id, MultipartFile file) {
        if (!merchantService.existsById(id)){
            throw new EntityNotFoundException("Merchant not found with ID: " + id);
        }
        ImageUploadService.Uploaded uploaded = imageUploadService.uploadMultiSize(file);
        ImageResponseDTO imageResponseDTO = imageService.create(imageMapper.convert(uploaded));
        return merchantService.addImage(id, imageResponseDTO.getId());
    }

    public void updateRate(Long id, Float rate) {
        if(!merchantService.existsById(id)){
            throw new IllegalArgumentException("Merchant not found with ID: " + id);
        }

        if (rate == null) {
            throw new IllegalArgumentException("Rate is null for Merchant ID: " + id);
        }

        merchantService.updateRate(id, rate);
    }

    public MerchantResponseDTO getById(Long id) {
        return merchantService.findOrException(id);
    }

}
