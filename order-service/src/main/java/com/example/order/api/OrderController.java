package com.example.order.api;

import com.example.order.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) { this.service=service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public OrderResponse create(@Valid @RequestBody OrderRequest request) { return service.create(request); }
    @GetMapping public List<OrderResponse> list() { return service.list(); }
    @GetMapping("/customer/{customerId}") public List<OrderResponse> byCustomer(@PathVariable Long customerId) { return service.byCustomer(customerId); }
}
