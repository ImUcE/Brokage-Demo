package com.example.brokage.controller;

import com.example.brokage.entity.Customer;
import com.example.brokage.entity.Order;
import com.example.brokage.enums.OrderSide;
import com.example.brokage.service.OrderService;
import com.example.brokage.service.SecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final SecurityService securityService;

    @PostMapping
    public Order createOrder(@RequestParam Long customerId,
                             @RequestParam String assetName,
                             @RequestParam OrderSide side,
                             @RequestParam Double size,
                             @RequestParam Double price) {
        if (!securityService.canAccessCustomerData(customerId)) {
            throw new RuntimeException("Yetkiniz yok");
        }
        Customer current = securityService.getCurrentCustomer();
        return orderService.createOrder(current, assetName, side, size, price);
    }

    @GetMapping
    public List<Order> listOrders(@RequestParam Long customerId,
                                  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
                                  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        if (!securityService.canAccessCustomerData(customerId)) {
            throw new RuntimeException("Yetkiniz yok");
        }
        Customer customer = securityService.getCurrentCustomer();
        return orderService.listOrders(customer, startDate, endDate);
    }

    @DeleteMapping("/{id}")
    public String cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return "Order canceled";
    }
}
