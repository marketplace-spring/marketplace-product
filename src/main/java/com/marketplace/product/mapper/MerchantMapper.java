package com.marketplace.product.mapper;

import com.marketplace.product.dto.request.MerchantCreateRequestDTO;
import com.marketplace.product.dto.response.MerchantResponseDTO;
import com.marketplace.product.entity.Merchant;
import org.springframework.stereotype.Service;

@Service
public class MerchantMapper {

    private final ImageMapper imageMapper;

    public MerchantMapper(
            ImageMapper imageMapper
    ) {
        this.imageMapper = imageMapper;
    }

    public MerchantResponseDTO convert(Merchant merchant) {
        MerchantResponseDTO responseDTO = new MerchantResponseDTO();
        responseDTO.setId(merchant.getId());
        responseDTO.setName(merchant.getName());
        responseDTO.setOfficialName(merchant.getOfficialName());
        responseDTO.setEmail(merchant.getEmail());
        responseDTO.setRate(merchant.getRate());
        responseDTO.setAddress(merchant.getAddress());
        responseDTO.setStatus(merchant.getStatus() != null ? merchant.getStatus().getName() : null);
        if (merchant.getLogoImage() != null) {
            responseDTO.setLogoImage(imageMapper.convert(merchant.getLogoImage()));
        }
        return responseDTO;
    }

    public Merchant convert(MerchantCreateRequestDTO merchantCreateRequestDTO) {
        Merchant merchant = new Merchant();
        merchant.setName(merchantCreateRequestDTO.getName());
        merchant.setOfficialName(merchantCreateRequestDTO.getOfficialName());
        merchant.setEmail(merchantCreateRequestDTO.getEmail());
        merchant.setAddress(merchantCreateRequestDTO.getAddress());

        return merchant;
    }
}
