package com.example.order.api;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderResponse(Long id, Long customerId, String productCode, Integer quantity, BigDecimal unitPrice, BigDecimal totalPrice, Instant createdAt) {}
