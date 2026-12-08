package com.refactoring.service.domain.output.repository;


import com.refactoring.domain.core.model.Order;

import java.util.Optional;

public interface OrderRepository {

    Optional<Order> findForProcessing(Long id);

    void markProcessed(Long id);

}
