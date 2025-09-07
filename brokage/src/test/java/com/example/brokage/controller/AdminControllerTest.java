package com.example.brokage.controller;

import com.example.brokage.entity.Customer;
import com.example.brokage.service.CustomerService;
import com.example.brokage.service.OrderService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class AdminControllerTest {

    @Test
    void testMatchOrder() throws Exception {
        OrderService orderService = Mockito.mock(OrderService.class);
        CustomerService customerService = Mockito.mock(CustomerService.class);

        AdminController controller = new AdminController(orderService, customerService);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        mockMvc.perform(post("/admin/matchOrder/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Order matched successfully"));

        verify(orderService, times(1)).matchOrder(1L);
    }

    @Test
    void testListUsers() throws Exception {
        OrderService orderService = Mockito.mock(OrderService.class);
        CustomerService customerService = Mockito.mock(CustomerService.class);

        AdminController controller = new AdminController(orderService, customerService);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        Customer c1 = new Customer();
        c1.setId(1L);
        c1.setUsername("alice");

        Customer c2 = new Customer();
        c2.setId(2L);
        c2.setUsername("bob");

        List<Customer> customers = Arrays.asList(c1, c2);
        when(customerService.listAllCustomers()).thenReturn(customers);

        mockMvc.perform(get("/admin/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].username").value("alice"))
                .andExpect(jsonPath("$[1].username").value("bob"));
    }
}
