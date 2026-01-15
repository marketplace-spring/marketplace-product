package com.marketplace.product.controller;

import com.marketplace.product.dto.request.ProductPoolAttributeCreateRequestDTO;
import com.marketplace.product.dto.request.ProductPoolCreateRequestDTO;
import com.marketplace.product.dto.request.ProductPoolSateUpdateRequestDTO;
import com.marketplace.product.dto.response.ProductPoolAttributeValueResponseDTO;
import com.marketplace.product.dto.response.ProductPoolColorResponseDTO;
import com.marketplace.product.dto.response.ProductPoolResponseDTO;
import com.marketplace.product.manager.ProductPoolManager;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/v1/product-pools")
public class ProductPoolController {


    private final ProductPoolManager productPoolManager;

    public ProductPoolController(
            ProductPoolManager productPoolManager
    ) {
        this.productPoolManager = productPoolManager;
    }

    @PostMapping
    public ResponseEntity<ProductPoolResponseDTO> create(@Valid @RequestBody ProductPoolCreateRequestDTO productPoolRequestDTO) {
        return ResponseEntity.ok(productPoolManager.create(productPoolRequestDTO));
    }

    @PostMapping("/{id}/add-image")
    public ResponseEntity<ProductPoolResponseDTO> addImage(
            @PathVariable Long id,
            @RequestPart(value = "image", required = true) MultipartFile file
    ) {
        return ResponseEntity.ok(productPoolManager.addImage(id, file));
    }

    @GetMapping("/full/{id}")
    public ResponseEntity<ProductPoolResponseDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(productPoolManager.convertRevertFull(id));
    }

    @PostMapping("/state-update")
    public ResponseEntity<ProductPoolResponseDTO> stateUpdate(@Valid @RequestBody ProductPoolSateUpdateRequestDTO productPoolSateUpdateRequestDTO) {
        return ResponseEntity.ok(productPoolManager.updateState(productPoolSateUpdateRequestDTO));
    }

    @PostMapping("/create-attributes")
    public ResponseEntity<List<ProductPoolAttributeValueResponseDTO>> createAttributes(@Valid @RequestBody Set<ProductPoolAttributeCreateRequestDTO> productPoolAttributeCreateRequestDTOS) {
        return ResponseEntity.ok(productPoolManager.createAttributes(productPoolAttributeCreateRequestDTOS));
    }

    @PostMapping("/create-colors")
    public ResponseEntity<List<ProductPoolColorResponseDTO>> createColors(@Valid @RequestBody Set<String> colors) {
        return ResponseEntity.ok(productPoolManager.createColors(colors));
    }

    @PutMapping("/{id}/rating")
    public ResponseEntity<Void> updateRate(@PathVariable("id") Long productId, @RequestParam("rate") Float rate) {
        productPoolManager.updateRate(productId, rate);
        return ResponseEntity.ok().build();
    }


}
