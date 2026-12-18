package com.example.customer.service;

import com.example.customer.api.CustomerRequest;
import com.example.customer.domain.Customer;
import com.example.customer.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {
    @Mock CustomerRepository repository;
    @InjectMocks CustomerService service;
    @Test void createRejectsDuplicateEmail() {
        when(repository.existsByEmailIgnoreCase("taken@example.com")).thenReturn(true);
        assertThrows(org.springframework.web.server.ResponseStatusException.class,
            () -> service.create(new CustomerRequest("Asha","Rao","taken@example.com")));
        verify(repository, never()).save(any());
    }
    @Test void getReturnsNotFoundForUnknownCustomer() {
        when(repository.findById(77L)).thenReturn(Optional.empty());
        assertThrows(org.springframework.web.server.ResponseStatusException.class, () -> service.get(77L));
    }
}
