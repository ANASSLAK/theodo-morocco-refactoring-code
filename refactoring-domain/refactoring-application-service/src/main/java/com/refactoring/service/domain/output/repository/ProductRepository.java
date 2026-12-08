package com.refactoring.service.domain.output.repository;

import com.refactoring.domain.core.model.Product;

public interface ProductRepository {

    Product findForAllocation(Long id);

    void updateStock(Long id, int available);

}
