package com.marketplace.product.service;

import com.marketplace.product.dto.request.BrandCreateRequestDTO;
import com.marketplace.product.dto.response.BrandResponseDTO;
import com.marketplace.product.entity.Brand;
import com.marketplace.product.mapper.BrandMapper;
import com.marketplace.product.repository.BrandRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandService {

    private final BrandRepository brandRepository;
    private final BrandMapper brandMapper;

    public BrandService(
            BrandRepository brandRepository,
            BrandMapper brandMapper
    ) {
        this.brandRepository = brandRepository;
        this.brandMapper = brandMapper;
    }

    public BrandResponseDTO create(BrandCreateRequestDTO brandCreateRequestDTO) {
        Brand brand = brandMapper.convert(brandCreateRequestDTO);
        if (brandRepository.existsByName(brandCreateRequestDTO.getName())) {
            throw new IllegalArgumentException("Brand with name " + brandCreateRequestDTO.getName() + " already exists");
        }
        brandRepository.save(brand);

        return brandMapper.convert(brand);
    }

    public List<BrandResponseDTO> getTopList(Integer limit, Integer offset) {
        Pageable topN = PageRequest.of(offset, limit);
        return brandRepository.getTopList(topN).stream().map(brandMapper::convert).toList();
    }
}
