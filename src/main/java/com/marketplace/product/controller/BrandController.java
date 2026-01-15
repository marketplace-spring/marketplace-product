package com.marketplace.product.controller;

import com.marketplace.product.dto.request.BrandCreateRequestDTO;
import com.marketplace.product.dto.response.BrandResponseDTO;
import com.marketplace.product.manager.BrandManager;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/brands")
public class BrandController {


    private final BrandManager brandManager;

    BrandController(BrandManager brandManager) {
        this.brandManager = brandManager;
    }

    @PostMapping
    public ResponseEntity<BrandResponseDTO> create(@RequestBody @Valid BrandCreateRequestDTO brandCreateRequestDTO) {
        return ResponseEntity.ok(brandManager.create(brandCreateRequestDTO));
    }

    @GetMapping("/top")
    public ResponseEntity<List<BrandResponseDTO>> list() {
        return ResponseEntity.ok(this.brandManager.getTopList());
    }
}
