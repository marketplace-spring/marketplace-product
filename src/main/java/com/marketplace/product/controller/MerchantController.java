package com.marketplace.product.controller;

import com.marketplace.product.dto.request.MerchantCreateRequestDTO;
import com.marketplace.product.dto.request.MerchantUpdateRequestDTO;
import com.marketplace.product.dto.response.MerchantResponseDTO;
import com.marketplace.product.manager.MerchantManager;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/merchants")
public class MerchantController {

    private final MerchantManager merchantManager;

    MerchantController(MerchantManager merchantManager) {
        this.merchantManager = merchantManager;
    }

    @PostMapping
    public ResponseEntity<MerchantResponseDTO> create(@Valid @RequestBody MerchantCreateRequestDTO request) {

        MerchantResponseDTO merchantResponseDTO = merchantManager.create(request);
        return ResponseEntity.ok(merchantResponseDTO);
    }

    @PutMapping
    public ResponseEntity<MerchantResponseDTO> update(@Valid @RequestBody MerchantUpdateRequestDTO request) {

        MerchantResponseDTO merchantResponseDTO = merchantManager.update(request);
        return ResponseEntity.ok(merchantResponseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MerchantResponseDTO> getMerchantById(@PathVariable Long id) {
        MerchantResponseDTO merchantResponseDTO = merchantManager.getById(id);
        return ResponseEntity.ok(merchantResponseDTO);
    }

    @PostMapping("/{id}/add-image")
    public ResponseEntity<MerchantResponseDTO> addImage(
            @PathVariable Long id,
            @RequestPart(value = "image", required = true) MultipartFile file
    ) {
        MerchantResponseDTO merchantResponseDTO = merchantManager.addImage(id, file);
        return ResponseEntity.ok(merchantResponseDTO);
    }

    @PutMapping("/{id}/rating")
    ResponseEntity<Void> updateRate(@PathVariable("id") Long merchantId, @RequestParam("rate") Float rate) {
        merchantManager.updateRate(merchantId, rate);
        return  ResponseEntity.ok().build();
    }

    @GetMapping("/top")
    public ResponseEntity<List<MerchantResponseDTO>> list() {
        return ResponseEntity.ok(this.merchantManager.getTopList());
    }
}
