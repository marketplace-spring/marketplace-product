package com.marketplace.product.service;

import com.marketplace.product.dto.request.ProductPoolVariantOptionCreateRequestDTO;
import com.marketplace.product.entity.ProductPoolVariantOption;
import com.marketplace.product.entity.ProductPoolVariantOptionValue;
import com.marketplace.product.repository.ProductPoolVariantOptionRepository;
import com.marketplace.product.repository.ProductPoolVariantOptionValueRepository;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang.WordUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class ProductPoolVariantOptionService {

    private final ProductPoolVariantOptionRepository productPoolVariantOptionRepository;
    private final ProductPoolVariantOptionValueRepository productPoolVariantOptionValueRepository;

    public ProductPoolVariantOptionValue create(ProductPoolVariantOptionCreateRequestDTO requestDTO) {
        ProductPoolVariantOption  productPoolVariantOption =  createOption(requestDTO.getName());
        return createOptionValue(requestDTO.getValue(), productPoolVariantOption);
    }

    private ProductPoolVariantOption createOption(String option) {
        String optionName = WordUtils.capitalizeFully(option.toLowerCase(Locale.of("tr")))
                .replaceAll("\\s+", " ");
        ProductPoolVariantOption existsOption = productPoolVariantOptionRepository.findByName(optionName)
                .orElse(null);
        if (existsOption != null) {
            return  existsOption;
        }

        ProductPoolVariantOption productPoolVariantOption = new ProductPoolVariantOption();
        productPoolVariantOption.setName(optionName);
        return productPoolVariantOptionRepository.save(productPoolVariantOption);
    }

    private ProductPoolVariantOptionValue createOptionValue(String optionValue, ProductPoolVariantOption  productPoolVariantOption) {
        String variantValueName = WordUtils.capitalizeFully(optionValue.toLowerCase(Locale.of("tr")))
                .replaceAll("\\s+", " ");
        ProductPoolVariantOptionValue existsOptionValue = productPoolVariantOptionValueRepository.findByNameAndOption(variantValueName, productPoolVariantOption)
                .orElse(null);
        if (existsOptionValue != null) {
            return  existsOptionValue;
        }

        ProductPoolVariantOptionValue productPoolVariantOptionValue = new ProductPoolVariantOptionValue();
        productPoolVariantOptionValue.setName(variantValueName);
        productPoolVariantOptionValue.setOption(productPoolVariantOption);
        return productPoolVariantOptionValueRepository.save(productPoolVariantOptionValue);

    }
}
