package com.refactoring.data.access.adapter;


import com.refactoring.data.access.entity.ProcessedOrderEntity;
import com.refactoring.data.access.repository.OrderJpaRepository;
import com.refactoring.domain.core.model.Order;
import com.refactoring.domain.core.model.Product;
import com.refactoring.service.domain.output.repository.OrderRepository;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Component
class JpaOrderRepository implements OrderRepository {

    private final OrderJpaRepository orders;

    private final JpaProductRepository  products;

    private final EntityManager entityManager;

    JpaOrderRepository(OrderJpaRepository orders,JpaProductRepository products ,EntityManager entityManager) {
        this.orders = orders;
        this.products = products;
        this.entityManager = entityManager;
    }

    @Override
    public Optional<Order> findForProcessing(Long id) {
        return orders.findForUpdate(id).map(ignored -> {
            boolean processed = entityManager.find(ProcessedOrderEntity.class, id) != null;
            Set<Product> items = processed
                    ? Set.of()
                    : orders.findProductIds(id).stream()
                    .sorted()
                    .map(products::findForAllocation)
                    .collect(Collectors.toCollection(LinkedHashSet::new));

            return new Order(id, processed, items);
        });
    }

    @Override
    public void markProcessed(Long id) {
        entityManager.persist(new ProcessedOrderEntity(id));
    }
}
