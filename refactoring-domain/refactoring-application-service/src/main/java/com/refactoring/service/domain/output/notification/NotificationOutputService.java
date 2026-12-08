package com.refactoring.service.domain.output.notification;

import java.time.LocalDate;

public interface NotificationOutputService {

     void sendDelayNotification(int leadTime, String productName);


     void sendOutOfStockNotification(String productName);


     void sendExpirationNotification(String productName, LocalDate expiryDate);

}
