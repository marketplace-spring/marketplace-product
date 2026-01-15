package com.marketplace.product.command;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.marketplace.product.entity.ProductPool;
import com.marketplace.product.repository.ProductPoolRepository;
import com.marketplace.product.service.KafkaProducerService;
import com.marketplace.product.service.ProductPoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Stream;

@Component
@Order(3)
@RequiredArgsConstructor
public class ProductSendKafkaForElasticCommand implements CommandLineRunner {


    private final ProductPoolService productPoolService;
    private final KafkaProducerService kafkaProducerService;
    private final ProductPoolRepository productPoolRepository;


    @Override
    @Transactional(readOnly = true)
    public void run(String... args) {

        Set<String> argList = Set.of(args);
        if (argList.isEmpty() || !argList.contains("Product-Send-Kafka-For-Elastic")) {
            return;
        }

        try (Stream<ProductPool> productPoolStream = productPoolRepository.streamAllProducts()){
            productPoolStream.forEach(productPool -> {
                var responseDTO = productPoolService.convertRevertFull(productPool);
                try {
                    kafkaProducerService.addUpdateProduct(responseDTO);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
                }
            });
        }
    }

}
