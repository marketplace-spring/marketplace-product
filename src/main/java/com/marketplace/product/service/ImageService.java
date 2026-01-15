package com.marketplace.product.service;

import com.marketplace.product.dto.ImageCreateDTO;
import com.marketplace.product.dto.response.ImageResponseDTO;
import com.marketplace.product.entity.Image;
import com.marketplace.product.mapper.ImageMapper;
import com.marketplace.product.repository.ImageRepository;
import org.springframework.stereotype.Service;

@Service
public class ImageService {

    private final ImageMapper imageMapper;
    private final ImageRepository imageRepository;

    ImageService(
            ImageMapper imageMapper,
            ImageRepository imageRepository
    ){
        this.imageMapper = imageMapper;
        this.imageRepository = imageRepository;
    }

    public ImageResponseDTO create(ImageCreateDTO imageCreateDTO) {
        Image image = imageMapper.convert(imageCreateDTO);
        imageRepository.save(image);
        return imageMapper.convert(image);
    }
}
