package com.marketplace.product.mapper;

import com.marketplace.product.dto.SuggestDTO;
import com.marketplace.product.entity.Brand;
import com.marketplace.product.entity.Category;
import com.marketplace.product.entity.Merchant;
import com.marketplace.product.entity.ProductPool;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

@Service
public class SuggestMapper {
    public SuggestDTO convert(Long refId, SuggestDTO.Type type, String text) {
        SuggestDTO suggestDTO = new SuggestDTO();
        suggestDTO.setRefId(refId);
        suggestDTO.setType(type);
        suggestDTO.setText(text);

        String suggestId = null;
        if (suggestDTO.getType().equals(SuggestDTO.Type.TEXT)) {
            suggestId = text.replaceAll("[^\\p{L}]", "");
        } else {
            suggestId = type.getValue() + refId.toString();
        }

        suggestDTO.setId(DigestUtils.md5DigestAsHex(suggestId.getBytes()));

        return suggestDTO;
    }

    public SuggestDTO convert(ProductPool productPool){
        return convert(null, SuggestDTO.Type.TEXT, productPool.getTitle());
    }

    public SuggestDTO convert(Category category){
        return convert(category.getId().longValue(), SuggestDTO.Type.CATEGORY, category.getName());
    }

    public SuggestDTO convert(Brand brand){
        return convert(brand.getId().longValue(), SuggestDTO.Type.BRAND, brand.getName());
    }

    public SuggestDTO convert(Merchant merchant){
        return convert(merchant.getId(), SuggestDTO.Type.MERCHANT, merchant.getName());
    }
}
