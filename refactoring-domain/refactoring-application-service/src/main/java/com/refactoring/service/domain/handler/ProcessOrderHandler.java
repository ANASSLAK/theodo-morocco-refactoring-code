package com.refactoring.service.domain.handler;


import com.refactoring.domain.core.model.*;
import com.refactoring.service.domain.exception.OrderNotFound;
import com.refactoring.service.domain.output.notification.NotificationOutputService;
import com.refactoring.service.domain.output.repository.OrderRepository;
import com.refactoring.service.domain.output.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.LocalDate;


@Component
public class ProcessOrderHandler {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private NotificationOutputService notificationService;

    @Autowired
    private Clock clock;


    @Transactional
    public Order processOrder(Long id) {
        var order = orderRepository.findForProcessing(id).orElseThrow(() -> new OrderNotFound(id));
        if (order.isProcessed()) {
            return order;
        }

        var today = LocalDate.now(clock);
        for (Long productId : order.getIds()) {
            allocate(productRepository.findForAllocation(productId), today);
        }
        orderRepository.markProcessed(id);
        return order;
    }

    private void allocate(Product product, LocalDate today) {
        var allocation = product.allocateOn(today);
        if (allocation.getRemainingStock() != product.getAvailable()) {
            productRepository.updateStock(product.getId(), allocation.getRemainingStock());
        }
        switch (allocation.getFulfillment()) {
            case FULFILLED -> { }
            case DELAYED -> notificationService.sendDelayNotification(product.getLeadTime(), product.getName());
            case UNAVAILABLE -> notificationService.sendOutOfStockNotification(product.getName());
            case EXPIRED -> notificationService.sendExpirationNotification(product.getName(), product.getExpiryDate());
        }
    }


}
