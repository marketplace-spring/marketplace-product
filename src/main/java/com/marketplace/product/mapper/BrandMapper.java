package com.marketplace.product.mapper;

import com.marketplace.product.dto.request.BrandCreateRequestDTO;
import com.marketplace.product.dto.response.BrandResponseDTO;
import com.marketplace.product.entity.Brand;
import org.springframework.stereotype.Service;


@Service
public class BrandMapper {

    public Brand convert(BrandCreateRequestDTO dto) {
        Brand brand = new Brand();
        brand.setName(dto.getName());
        brand.setFullName(dto.getFullName());
        return brand;
    }

    public BrandResponseDTO convert(Brand brand) {
        BrandResponseDTO brandResponseDTO = new BrandResponseDTO();
        brandResponseDTO.setId(brand.getId());
        brandResponseDTO.setName(brand.getName());
        brandResponseDTO.setFullName(brand.getFullName());
        return brandResponseDTO;
    }
}
