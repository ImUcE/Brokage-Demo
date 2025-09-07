package com.example.brokage.service;

import com.example.brokage.entity.Customer;
import com.example.brokage.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

class SecurityServiceTest {


    @Test
    void testGetCurrentCustomer() {
        CustomerRepository repository = Mockito.mock(CustomerRepository.class);
        SecurityService securityService = new SecurityService(repository);

        Customer customer = new Customer();
        customer.setId(1L);
        customer.setUsername("alice");

        Authentication authentication = Mockito.mock(Authentication.class);
        when(authentication.getName()).thenReturn("alice");

        SecurityContext context = Mockito.mock(SecurityContext.class);
        when(context.getAuthentication()).thenReturn(authentication);
        SecurityContextHolder.setContext(context);

        when(repository.findByUsername("alice")).thenReturn(Optional.of(customer));

        Customer result = securityService.getCurrentCustomer();

        assertEquals("alice", result.getUsername());
    }
}
