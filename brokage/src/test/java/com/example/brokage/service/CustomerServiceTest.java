package com.example.brokage.service;

import com.example.brokage.entity.Customer;
import com.example.brokage.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class CustomerServiceTest {

    @Test
    void testListAllCustomers() {
        CustomerRepository repository = Mockito.mock(CustomerRepository.class);
        CustomerService customerService = new CustomerService(repository);

        Customer c1 = new Customer();
        c1.setId(1L);
        c1.setUsername("alice");

        Customer c2 = new Customer();
        c2.setId(2L);
        c2.setUsername("bob");

        when(repository.findAll()).thenReturn(Arrays.asList(c1, c2));

        List<Customer> customers = customerService.listAllCustomers();

        assertEquals(2, customers.size());
        assertEquals("alice", customers.get(0).getUsername());
    }
}
