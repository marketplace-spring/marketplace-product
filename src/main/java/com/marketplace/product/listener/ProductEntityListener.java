package com.marketplace.product.listener;

import com.marketplace.product.entity.ProductPool;
import com.marketplace.product.enums.ProductStateEnum;
import com.marketplace.product.mapper.SuggestMapper;
import com.marketplace.product.service.KafkaProducerService;
import com.marketplace.product.service.ProductPoolService;
import jakarta.persistence.PostUpdate;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;

@Slf4j
public class ProductEntityListener {

    private final KafkaProducerService kafkaProducerService;
    private final SuggestMapper suggestMapper;
    private final ProductPoolService productPoolService;

    ProductEntityListener(
            KafkaProducerService kafkaProducerService,
            SuggestMapper suggestMapper,
            @Lazy ProductPoolService productPoolService) {
        this.kafkaProducerService = kafkaProducerService;
        this.suggestMapper = suggestMapper;
        this.productPoolService = productPoolService;
    }

    @PostUpdate
    private void postUpdate(ProductPool productPool){
        if (productPool != null && productPool.getId() != null) {
            if (productPool.getState() != null && productPool.getState().getName() == ProductStateEnum.ACTIVE) {
                try {
                    kafkaProducerService.addUpdateSuggest(suggestMapper.convert(productPool));
                    kafkaProducerService.addUpdateProduct(productPoolService.convertRevertFull(productPool));
                    log.info("Updated product send kafka for elastic with ID: {}", productPool.getId());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
