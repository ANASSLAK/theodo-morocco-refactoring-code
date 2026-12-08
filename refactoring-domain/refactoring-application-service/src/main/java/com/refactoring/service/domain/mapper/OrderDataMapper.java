package com.refactoring.service.domain.mapper;

import com.refactoring.domain.core.model.Order;
import com.refactoring.service.domain.dto.ProcessOrderResult;
import org.springframework.stereotype.Component;


@Component
public class OrderDataMapper {

    public ProcessOrderResult map(Order order) {
        return new ProcessOrderResult(order.getId());
    }

}
