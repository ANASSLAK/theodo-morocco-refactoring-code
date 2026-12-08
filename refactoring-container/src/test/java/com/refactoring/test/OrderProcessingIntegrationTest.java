package com.refactoring.test;

import com.refactoring.infrastucture.adapter.NotificationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = {
        "server.address=127.0.0.1",
        "spring.datasource.url=jdbc:h2:mem:order-tests;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=anass",
        "spring.datasource.password=laktaibi"
})
public class OrderProcessingIntegrationTest {

    @Autowired
    MockMvc mvc;

    @Autowired
    JdbcTemplate jdbc;

    @MockitoBean
    NotificationService notifications;

    private static final LocalDate TODAY = LocalDate.of(2026, 6, 10);

    @Test
    void returnsNotFoundForAnUnknownOrder() throws Exception {
        mvc.perform(post("/api/orders/999/processOrder").contextPath("/api")).andExpect(status().isNotFound());
    }
    @Test
    void processesTheOrderAndNotifiesOnlyOnceWhenTheRequestIsRetried() throws Exception {
        order(100L);
        item(100L, 101L, "NORMAL", 4, 3, null, null, null);
        item(100L, 102L, "NORMAL", 0, 5, null, null, null);
        item(100L, 103L, "SEASONAL", 0, 3, null, TODAY.minusDays(2), TODAY.plusDays(2));
        item(100L, 104L, "EXPIRABLE", 8, 2, TODAY.minusDays(1), null, null);
        item(100L, 105L, "EXPIRABLE", 4, 2, TODAY, null, null);

        process(100L);
        process(100L);

        assertEquals(3, stock(101L));
        assertEquals(0, stock(104L));
        assertEquals(3, stock(105L));
        verify(notifications).sendDelayNotification(5, "product-102");
        verify(notifications).sendOutOfStockNotification("product-103");
        verify(notifications).sendExpirationNotification("product-104", TODAY.minusDays(1));
        verifyNoMoreInteractions(notifications);
    }

    private void process(long orderId) throws Exception {
        mvc.perform(post("/api/orders/{id}/processOrder", orderId).contextPath("/api"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.id").value(orderId));
    }

    private void order(long orderId) {
        jdbc.update("INSERT INTO orders (id) VALUES (?)", orderId);
    }


    private void item(long orderId, long productId, String type, int available, int leadTime,
                      LocalDate expiry, LocalDate start, LocalDate end) {
        jdbc.update("""
                INSERT INTO products (id, type, name, available, lead_time, expiry_date, season_start_date, season_end_date)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """, productId, type, "product-" + productId, available, leadTime, expiry, start, end);
        link(orderId, productId);
    }


    private void link(long orderId, long productId) {
        jdbc.update("INSERT INTO order_items (order_id, product_id) VALUES (?, ?)", orderId, productId);
    }

    private int stock(long productId) {
        return jdbc.queryForObject("SELECT available FROM products WHERE id = ?", Integer.class, productId);
    }

}
