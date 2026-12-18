package com.example.order.service;

import com.example.order.api.OrderRequest;
import com.example.order.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

class OrderServiceTest {
    @Test void serviceCanBeConstructedWithRepositoryAndClientBuilder() {
        OrderService service = new OrderService(mock(OrderRepository.class), RestClient.builder());
        assertNotNull(service);
    }
}
