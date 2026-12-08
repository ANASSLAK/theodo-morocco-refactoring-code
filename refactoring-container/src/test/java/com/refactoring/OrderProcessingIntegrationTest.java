package com.refactoring;

import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = {
        "server.address=127.0.0.1",
        "spring.datasource.url=jdbc:h2:mem:order-tests;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=anass",
        "spring.datasource.password=laktaibi"
})
public class OrderProcessingIntegrationTest {

}
