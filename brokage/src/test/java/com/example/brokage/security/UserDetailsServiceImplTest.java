package com.example.brokage.security;

import com.example.brokage.config.UserDetailsServiceImpl;
import com.example.brokage.entity.Customer;
import com.example.brokage.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class UserDetailsServiceImplTest {

    @Test
    void testLoadUserByUsername_success() {
        CustomerRepository repository = Mockito.mock(CustomerRepository.class);
        UserDetailsServiceImpl service = new UserDetailsServiceImpl(repository);

        Customer customer = new Customer();
        customer.setId(1L);
        customer.setUsername("alice");
        customer.setPassword("123");
        customer.setAdmin(false);

        when(repository.findByUsername("alice")).thenReturn(Optional.of(customer));

        UserDetails userDetails = service.loadUserByUsername("alice");

        assertEquals("alice", userDetails.getUsername());
        assertEquals("123", userDetails.getPassword());
    }

    @Test
    void testLoadUserByUsername_notFound() {
        CustomerRepository repository = Mockito.mock(CustomerRepository.class);
        UserDetailsServiceImpl service = new UserDetailsServiceImpl(repository);

        when(repository.findByUsername("unknown")).thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class, () -> {
            service.loadUserByUsername("unknown");
        });
    }
}
