package com.marketplace.product.command;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.marketplace.product.dto.SuggestDTO;
import com.marketplace.product.entity.Brand;
import com.marketplace.product.entity.Category;
import com.marketplace.product.entity.Merchant;
import com.marketplace.product.entity.ProductPool;
import com.marketplace.product.mapper.SuggestMapper;
import com.marketplace.product.repository.BrandRepository;
import com.marketplace.product.repository.CategoryRepository;
import com.marketplace.product.repository.MerchantRepository;
import com.marketplace.product.repository.ProductPoolRepository;
import com.marketplace.product.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

@Component
@Order(3)
@RequiredArgsConstructor
public class SuggestSendKafkaForElasticCommand implements CommandLineRunner {

    private final KafkaProducerService kafkaProducerService;
    private final ProductPoolRepository productPoolRepository;
    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;
    private final MerchantRepository merchantRepository;
    private final SuggestMapper suggestMapper;

    @Override
    @Transactional(readOnly = true)
    public void run(String... args) throws Exception {

        Set<String> argList = Set.of(args);
        if (argList.isEmpty() || !argList.contains("Suggest-Send-Kafka-For-Elastic")) {
            return;
        }

        List<Category> categories = categoryRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
        for (var category : categories){
            var suggestDTO = suggestMapper.convert(category);
            kafkaProducerService.addUpdateSuggest(suggestDTO);
        }

        List<Brand> brands = brandRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
        for (var brand : brands){
            var suggestDTO = suggestMapper.convert(brand);
            kafkaProducerService.addUpdateSuggest(suggestDTO);
        }

        List<Merchant> merchants = merchantRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
        for (var merchant : merchants){
            var suggestDTO = suggestMapper.convert(merchant);
            kafkaProducerService.addUpdateSuggest(suggestDTO);
        }

        try (Stream<ProductPool> productPoolStream = productPoolRepository.streamAllProducts()){
            productPoolStream.forEach(productPool -> {
                var suggestDTO = suggestMapper.convert(productPool);
                try {
                    kafkaProducerService.addUpdateSuggest(suggestDTO);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
                }
            });
        }
    }

}
