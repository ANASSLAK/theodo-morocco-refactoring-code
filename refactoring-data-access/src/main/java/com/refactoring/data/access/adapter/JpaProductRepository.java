package com.refactoring.data.access.adapter;


import com.refactoring.data.access.entity.ProductEntity;
import com.refactoring.data.access.mapper.ProductDataAccessMapper;
import com.refactoring.data.access.repository.ProductJpaRepository;
import com.refactoring.domain.core.model.Product;
import com.refactoring.service.domain.output.repository.ProductRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Component
class JpaProductRepository implements ProductRepository {
    private final ProductJpaRepository products;
    private final ProductDataAccessMapper mapper;

    JpaProductRepository(ProductJpaRepository products, ProductDataAccessMapper mapper) {
        this.products = products;
        this.mapper = mapper;
    }

    @Override
    public Product findForAllocation(Long id) {
        return mapper.toDomain(products.findForUpdate(id).orElseThrow());
    }

    @Override
    public void updateStock(Long id, int available) {
        // findForAllocation already locked and loaded this entity in the current transaction.
        ProductEntity product = products.findById(id).orElseThrow();
        product.setAvailable(available);
    }
}
