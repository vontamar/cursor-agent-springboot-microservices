package com.example.order.service;

import com.example.order.api.*;
import com.example.order.domain.PurchaseOrder;
import com.example.order.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class OrderService {
    private final OrderRepository repository;
    private final RestClient customerClient;
    public OrderService(OrderRepository repository, RestClient.Builder builder) { this.repository=repository; this.customerClient=builder.baseUrl("http://customer-service").build(); }
    public OrderResponse create(OrderRequest request) {
        try {
            customerClient.get().uri("/api/customers/{id}", request.customerId()).retrieve().body(CustomerSummary.class);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot create an order for an unknown customer");
        } catch (RuntimeException ex) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Customer Service is currently unavailable");
        }
        PurchaseOrder saved=repository.save(new PurchaseOrder(request.customerId(), request.productCode().trim(), request.quantity(), request.unitPrice()));
        return toResponse(saved);
    }
    @Transactional(readOnly=true) public List<OrderResponse> list() { return repository.findAll().stream().map(this::toResponse).toList(); }
    @Transactional(readOnly=true) public List<OrderResponse> byCustomer(Long customerId) { return repository.findByCustomerId(customerId).stream().map(this::toResponse).toList(); }
    private OrderResponse toResponse(PurchaseOrder o) { return new OrderResponse(o.getId(),o.getCustomerId(),o.getProductCode(),o.getQuantity(),o.getUnitPrice(),o.getUnitPrice().multiply(java.math.BigDecimal.valueOf(o.getQuantity())),o.getCreatedAt()); }
}
