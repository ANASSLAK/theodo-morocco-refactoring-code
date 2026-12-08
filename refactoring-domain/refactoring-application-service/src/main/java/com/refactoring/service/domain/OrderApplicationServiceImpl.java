package com.refactoring.service.domain;

import com.refactoring.domain.core.model.Order;
import com.refactoring.service.domain.handler.ProcessOrderHandler;
import com.refactoring.service.domain.input.OrderApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class OrderApplicationServiceImpl implements OrderApplicationService {

    @Autowired
    private ProcessOrderHandler handler;

    @Override
    public Order processOrder(Long id) {
        return handler.processOrder(id);
    }
}
