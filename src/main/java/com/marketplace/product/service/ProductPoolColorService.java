package com.marketplace.product.service;

import com.marketplace.product.entity.ProductPoolColor;
import com.marketplace.product.repository.ProductPoolColorRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang.WordUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class ProductPoolColorService {

    private final ProductPoolColorRepository productPoolColorRepository;


    public ProductPoolColor create(String color) {

        ProductPoolColor productPoolColor = new ProductPoolColor();
        productPoolColor.setName(WordUtils.capitalizeFully(color.toLowerCase(Locale.of("tr"))));
        productPoolColor.setCode(productPoolColor.getName().replaceAll("\\s", ""));

        ProductPoolColor existsColor = productPoolColorRepository.findByCode(productPoolColor.getCode())
                .orElse(null);
        if (existsColor != null) {
            return existsColor;
        }

        return productPoolColorRepository.save(productPoolColor);
    }
}
