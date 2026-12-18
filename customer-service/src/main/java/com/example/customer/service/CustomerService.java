package com.example.customer.service;

import com.example.customer.api.CustomerRequest;
import com.example.customer.api.CustomerResponse;
import com.example.customer.domain.Customer;
import com.example.customer.repository.CustomerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@Transactional
public class CustomerService {
    private final CustomerRepository repository;
    public CustomerService(CustomerRepository repository) { this.repository=repository; }
    public CustomerResponse create(CustomerRequest request) {
        if (repository.existsByEmailIgnoreCase(request.email())) throw new ResponseStatusException(HttpStatus.CONFLICT, "A customer with this email already exists");
        Customer saved=repository.save(new Customer(request.firstName().trim(), request.lastName().trim(), request.email().trim().toLowerCase()));
        return toResponse(saved);
    }
    @Transactional(readOnly=true) public CustomerResponse get(Long id) { return toResponse(repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"))); }
    @Transactional(readOnly=true) public List<CustomerResponse> list() { return repository.findAll().stream().map(this::toResponse).toList(); }
    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer=repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
        String email=request.email().trim().toLowerCase();
        if (!customer.getEmail().equalsIgnoreCase(email) && repository.existsByEmailIgnoreCase(email)) throw new ResponseStatusException(HttpStatus.CONFLICT, "A customer with this email already exists");
        customer.update(request.firstName().trim(), request.lastName().trim(), email);
        return toResponse(customer);
    }
    public void delete(Long id) { if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"); repository.deleteById(id); }
    private CustomerResponse toResponse(Customer c) { return new CustomerResponse(c.getId(), c.getFirstName(), c.getLastName(), c.getEmail()); }
}
