package com.marketplace.product.service;

import com.marketplace.product.dto.request.MerchantCreateRequestDTO;
import com.marketplace.product.dto.request.MerchantUpdateRequestDTO;
import com.marketplace.product.dto.response.MerchantResponseDTO;
import com.marketplace.product.entity.Merchant;
import com.marketplace.product.entity.MerchantStatus;
import com.marketplace.product.mapper.MerchantMapper;
import com.marketplace.product.repository.ImageRepository;
import com.marketplace.product.repository.MerchantRepository;
import com.marketplace.product.repository.MerchantStatusRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class MerchantService {


    private final MerchantRepository merchantRepository;
    private final MerchantStatusRepository merchantStatusRepository;
    private final MerchantMapper merchantMapper;
    private final ImageRepository imageRepository;

    public MerchantService(
            MerchantRepository merchantRepository,
            MerchantStatusRepository merchantStatusRepository,
            MerchantMapper merchantMapper,
            ImageRepository imageRepository){
        this.merchantRepository = merchantRepository;
        this.merchantStatusRepository = merchantStatusRepository;
        this.merchantMapper = merchantMapper;
        this.imageRepository = imageRepository;
    }

    public Optional<Merchant> findById(Long id) {
        return merchantRepository.findById(id);
    }

    public List<MerchantResponseDTO> getTopList(Integer limit, Integer offset) {
        Pageable topN = PageRequest.of(offset, limit);
        return merchantRepository.getTopList(topN).stream().map(merchantMapper::convert).toList();
    }

    public MerchantResponseDTO create(MerchantCreateRequestDTO merchantCreateRequestDTO) {
        Merchant merchant = merchantMapper.convert(merchantCreateRequestDTO);

        //istenirse aynı e-mail ile başka merchant alınmayabilir
        //if (merchantRepository.findByEmail(merchantCreateRequestDTO.getEmail()).isPresent()) {
            //throw new IllegalArgumentException("Merchant with this email already exists.");
        //}

        MerchantStatus defaultStatus = merchantStatusRepository.findById(MerchantStatus.Status.PENDING.getValue())
                .orElseThrow(() -> new EntityNotFoundException("Default status 'Pending' not found. Please create it."));

        merchant.setRate(0f);
        merchant.setStatus(defaultStatus);
        merchantRepository.save(merchant);
        return merchantMapper.convert(merchant);
    }

    public MerchantResponseDTO update(MerchantUpdateRequestDTO merchantUpdateRequestDTO) {
        Merchant merchant = merchantRepository.findById(merchantUpdateRequestDTO.getId())
                .orElseThrow(() -> new EntityNotFoundException("Merchant not found with ID: " + merchantUpdateRequestDTO.getId()));

        MerchantStatus merchantStatus = merchantStatusRepository.findByName(merchantUpdateRequestDTO.getStatus())
                .orElseThrow(() -> new EntityNotFoundException("Merchant Status not found with Name: "+merchantUpdateRequestDTO.getStatus()));

        merchant.setName(merchantUpdateRequestDTO.getName());
        merchant.setOfficialName(merchantUpdateRequestDTO.getOfficialName());
        merchant.setAddress(merchantUpdateRequestDTO.getAddress());
        merchant.setStatus(merchantStatus);

        merchantRepository.save(merchant);

        return merchantMapper.convert(merchant);
    }

    @Transactional
    public void updateRate(Long id, Float rate) {
        System.out.println(List.of(rate, id));
        merchantRepository.updateRate(id, rate);
    }

    public MerchantResponseDTO findOrException(Long id) {
        return merchantRepository.findById(id)
                .map(merchantMapper::convert)
                .orElseThrow(() -> new EntityNotFoundException("Merchant not found with ID: " + id));
    }

    public boolean existsById(Long id) {
        return merchantRepository.existsById(id);
    }

    public MerchantResponseDTO addImage(Long id, Long imageId) {
        Merchant merchant = merchantRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Merchant not found with ID: " + id));
        merchant.setLogoImage(imageRepository.findById(imageId).orElse(null));
        merchantRepository.save(merchant);
        return merchantMapper.convert(merchant);
    }
}
