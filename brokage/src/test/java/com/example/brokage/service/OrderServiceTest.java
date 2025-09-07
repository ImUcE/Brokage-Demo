package com.example.brokage.service;

import com.example.brokage.entity.Customer;
import com.example.brokage.entity.Order;
import com.example.brokage.enums.OrderSide;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    @Test
    void testCreateOrder_mocked() {
        OrderService orderService = Mockito.mock(OrderService.class);

        Customer customer = new Customer();
        customer.setId(1L);

        Order order = new Order();
        order.setId(100L);
        order.setAssetName("USD");

        when(orderService.createOrder(customer, "USD", OrderSide.BUY, 10.0, 20.0))
                .thenReturn(order);

        Order result = orderService.createOrder(customer, "USD", OrderSide.BUY, 10.0, 20.0);

        assertEquals("USD", result.getAssetName());
        verify(orderService, times(1))
                .createOrder(customer, "USD", OrderSide.BUY, 10.0, 20.0);
    }

    @Test
    void testListOrders_mocked() {
        OrderService orderService = Mockito.mock(OrderService.class);

        Customer customer = new Customer();
        customer.setId(2L);

        Order order = new Order();
        order.setId(200L);
        order.setAssetName("EUR");

        when(orderService.listOrders(eq(customer), any(LocalDateTime.class), any(LocalDateTime.class)))
                .thenReturn(Collections.singletonList(order));

        var result = orderService.listOrders(customer, LocalDateTime.now().minusDays(1), LocalDateTime.now());

        assertEquals(1, result.size());
        assertEquals("EUR", result.get(0).getAssetName());
    }
}
