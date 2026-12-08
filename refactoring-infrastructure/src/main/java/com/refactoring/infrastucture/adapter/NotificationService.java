package com.refactoring.infrastucture.adapter;

import com.refactoring.service.domain.output.notification.NotificationOutputService;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

// WARN: Should not be changed during the exercise

@Component
public class NotificationService implements NotificationOutputService {
    @Override
    public void sendDelayNotification(int leadTime, String productName) {

    }

    @Override
    public void sendOutOfStockNotification(String productName) {

    }

    @Override
    public void sendExpirationNotification(String productName, LocalDate expiryDate) {

    }
}
