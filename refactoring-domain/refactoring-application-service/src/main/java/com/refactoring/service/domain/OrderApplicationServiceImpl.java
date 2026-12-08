package com.refactoring.service.domain;

import com.refactoring.domain.core.model.Order;
import com.refactoring.service.domain.input.OrderApplicationService;
import org.springframework.stereotype.Component;


@Component
public class OrderApplicationServiceImpl implements OrderApplicationService {

    @Override
    public Order processOrder(Long id) {
        return null;
    }
}
