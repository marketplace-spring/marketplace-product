package com.marketplace.product.manager;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.marketplace.product.dto.request.BrandCreateRequestDTO;
import com.marketplace.product.dto.response.BrandResponseDTO;
import com.marketplace.product.service.BrandService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandManager {

    private final BrandService brandService;

    public BrandManager(
            BrandService brandService
    ) {
        this.brandService = brandService;
    }

    public BrandResponseDTO create(BrandCreateRequestDTO brandCreateRequestDTO) {

        return brandService.create(brandCreateRequestDTO);
    }

    public List<BrandResponseDTO> getTopList() {
        return this.brandService.getTopList(100, 0);
    }
}
