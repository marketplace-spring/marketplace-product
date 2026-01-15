package com.marketplace.product.command;

import com.marketplace.product.entity.MerchantStatus;
import com.marketplace.product.entity.ProductPoolGender;
import com.marketplace.product.entity.ProductPoolState;
import com.marketplace.product.enums.GenderTypeEnum;
import com.marketplace.product.enums.MerchantStatusEnum;
import com.marketplace.product.enums.ProductStateEnum;
import com.marketplace.product.repository.MerchantStatusRepository;
import com.marketplace.product.repository.ProductPoolGenderRepository;
import com.marketplace.product.repository.ProductPoolStateRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Order(1)
public class RequireDataCommand implements CommandLineRunner {

    private final MerchantStatusRepository merchantStatusRepository;
    private final ProductPoolGenderRepository productPoolGenderRepository;
    private final ProductPoolStateRepository productPoolStateRepository;

    RequireDataCommand(
            MerchantStatusRepository merchantStatusRepository,
            ProductPoolGenderRepository productPoolGenderRepository,
            ProductPoolStateRepository productPoolStateRepository
    ) {
        this.merchantStatusRepository = merchantStatusRepository;
        this.productPoolGenderRepository = productPoolGenderRepository;
        this.productPoolStateRepository = productPoolStateRepository;
    }

    @Override
    public void run(String... args){
        Arrays.stream(MerchantStatusEnum.values()).forEach(status -> {
           if (!merchantStatusRepository.existsById(status.getValue())) {
               MerchantStatus merchantStatus = new MerchantStatus();
               merchantStatus.setId(status.getValue());
               merchantStatus.setName(status);
               merchantStatusRepository.save(merchantStatus);
           }
        });

        Arrays.stream(GenderTypeEnum.values()).forEach(type -> {
            if (!productPoolGenderRepository.existsById(type.getValue())) {
                ProductPoolGender productPoolGender = new ProductPoolGender();
                productPoolGender.setId(type.getValue());
                productPoolGender.setName(type);
                productPoolGenderRepository.save(productPoolGender);
            }
        });

        Arrays.stream(ProductStateEnum.values()).forEach(productStateEnum -> {
            if (!productPoolStateRepository.existsById(productStateEnum.getValue())) {
                ProductPoolState productPoolState = new ProductPoolState();
                productPoolState.setId(productStateEnum.getValue());
                productPoolState.setName(productStateEnum);
                productPoolStateRepository.save(productPoolState);
            }
        });
    }
}
