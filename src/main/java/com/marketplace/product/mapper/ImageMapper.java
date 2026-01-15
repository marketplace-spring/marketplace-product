package com.marketplace.product.mapper;

import com.marketplace.product.dto.ImageCreateDTO;
import com.marketplace.product.dto.response.ImageResponseDTO;
import com.marketplace.product.entity.Image;
import com.marketplace.product.service.ImageUploadService;
import org.springframework.stereotype.Service;

@Service
public class ImageMapper {
    public ImageResponseDTO convert(Image image) {
        ImageResponseDTO responseDTO = new ImageResponseDTO();
        responseDTO.setId(image.getId());
        responseDTO.setLarge(image.getLarge());
        responseDTO.setMedium(image.getMedium());
        responseDTO.setSmall(image.getSmall());
        return responseDTO;
    }

    public ImageCreateDTO convert(ImageUploadService.Uploaded uploaded) {
        ImageCreateDTO imageCreateDTO = new ImageCreateDTO();
        imageCreateDTO.setLarge(uploaded.root() + uploaded.large());
        imageCreateDTO.setMedium(uploaded.root() + uploaded.medium());
        imageCreateDTO.setSmall(uploaded.root() + uploaded.small());
        return imageCreateDTO;
    }

    public Image convert(ImageCreateDTO imageCreateDTO){
        Image image = new Image();
        image.setLarge(imageCreateDTO.getLarge());
        image.setMedium(imageCreateDTO.getMedium());
        image.setSmall(imageCreateDTO.getSmall());
        return image;
    }

}
