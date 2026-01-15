package com.marketplace.product.controller;

import com.marketplace.product.dto.request.ProductPoolVariantCreateRequestDTO;
import com.marketplace.product.dto.request.ProductPoolVariantOptionCreateRequestDTO;
import com.marketplace.product.dto.response.ProductPoolVariantOptionValueResponseDTO;
import com.marketplace.product.dto.response.ProductPoolVariantResponseDTO;
import com.marketplace.product.manager.ProductPoolVariantManager;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/v1/product-pool-variants")
public class ProductPoolVariantController {


    private final ProductPoolVariantManager productPoolVariantManager;

    public ProductPoolVariantController(
            ProductPoolVariantManager productPoolVariantManager
    ) {
        this.productPoolVariantManager = productPoolVariantManager;
    }

    @PostMapping
    public ResponseEntity<ProductPoolVariantResponseDTO> create(@Valid @RequestBody ProductPoolVariantCreateRequestDTO requestDTO) {
        return ResponseEntity.ok(productPoolVariantManager.create(requestDTO));
    }

    @PostMapping("/create-options")
    public ResponseEntity<List<ProductPoolVariantOptionValueResponseDTO>> createOptions(@Valid @RequestBody Set<ProductPoolVariantOptionCreateRequestDTO> productPoolVariantOptionCreateRequestDTOS) {
        return ResponseEntity.ok(productPoolVariantManager.createOptions(productPoolVariantOptionCreateRequestDTOS));
    }
}
