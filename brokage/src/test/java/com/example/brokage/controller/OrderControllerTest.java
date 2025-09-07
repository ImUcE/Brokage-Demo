package com.example.brokage.controller;

import com.example.brokage.entity.Customer;
import com.example.brokage.entity.Order;
import com.example.brokage.enums.OrderSide;
import com.example.brokage.service.OrderService;
import com.example.brokage.service.SecurityService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class OrderControllerTest {

    @Test
    void testCreateOrder_success() throws Exception {
        OrderService orderService = Mockito.mock(OrderService.class);
        SecurityService securityService = Mockito.mock(SecurityService.class);

        OrderController controller = new OrderController(orderService, securityService);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        Customer customer = new Customer();
        customer.setId(1L);
        customer.setUsername("alice");

        Order order = new Order();
        order.setId(100L);
        order.setAssetName("USD");
        order.setSize(10.0);
        order.setPrice(20.0);
        // order.setSide(OrderSide.BUY);

        when(securityService.canAccessCustomerData(1L)).thenReturn(true);
        when(securityService.getCurrentCustomer()).thenReturn(customer);
        when(orderService.createOrder(customer, "USD", OrderSide.BUY, 10.0, 20.0)).thenReturn(order);

        mockMvc.perform(post("/orders")
                        .param("customerId", "1")
                        .param("assetName", "USD")
                        .param("side", "BUY")
                        .param("size", "10.0")
                        .param("price", "20.0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.assetName").value("USD"));
    }

    @Test
    void testListOrders_success() throws Exception {
        OrderService orderService = Mockito.mock(OrderService.class);
        SecurityService securityService = Mockito.mock(SecurityService.class);

        OrderController controller = new OrderController(orderService, securityService);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        Customer customer = new Customer();
        customer.setId(2L);
        customer.setUsername("bob");

        Order order = new Order();
        order.setId(200L);
        order.setAssetName("EUR");
        order.setSize(5.0);
        order.setPrice(15.0);
        // order.setSide(OrderSide.SELL);

        when(securityService.canAccessCustomerData(2L)).thenReturn(true);
        when(securityService.getCurrentCustomer()).thenReturn(customer);
        when(orderService.listOrders(eq(customer), any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(Collections.singletonList(order));

        mockMvc.perform(get("/orders")
                        .param("customerId", "2")
                        .param("startDate", "2025-01-01T00:00:00")
                        .param("endDate", "2025-01-10T00:00:00"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].assetName").value("EUR"));
        // side assert yok
    }

    @Test
    void testCancelOrder() throws Exception {
        OrderService orderService = Mockito.mock(OrderService.class);
        SecurityService securityService = Mockito.mock(SecurityService.class);

        OrderController controller = new OrderController(orderService, securityService);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        mockMvc.perform(delete("/orders/123"))
                .andExpect(status().isOk())
                .andExpect(content().string("Order canceled"));

        verify(orderService, times(1)).cancelOrder(123L);
    }
}
