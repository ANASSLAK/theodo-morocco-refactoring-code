package com.refactoring.data.access.mapper;


import com.refactoring.data.access.entity.ProductEntity;
import com.refactoring.domain.core.model.Product;
import com.refactoring.domain.core.model.ProductType;
import org.springframework.stereotype.Component;

@Component
public class ProductDataAccessMapper {

    public Product toDomain(ProductEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Product(
                entity.getId(),
                entity.getLeadTime(),
                entity.getAvailable(),
                ProductType.valueOf(entity.getType()),
                entity.getName(),
                entity.getExpiryDate(),
                entity.getSeasonStartDate(),
                entity.getSeasonEndDate()
        );
    }
}
