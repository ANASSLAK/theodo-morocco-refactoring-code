package com.refactoring;

import com.refactoring.infrastucture.adapter.NotificationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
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


    @Test
    void returnsNotFoundForAnUnknownOrder() throws Exception {
        mvc.perform(post("/api/orders/999/processOrder").contextPath("/api")).andExpect(status().isNotFound());
    }




}
