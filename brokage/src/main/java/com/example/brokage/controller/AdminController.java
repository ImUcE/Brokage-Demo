package com.example.brokage.controller;

import com.example.brokage.entity.Customer;
import com.example.brokage.service.CustomerService;
import com.example.brokage.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final OrderService orderService;
    private final CustomerService customerService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/matchOrder/{id}")
    public String matchOrder(@PathVariable Long id) {
        orderService.matchOrder(id);
        return "Order matched successfully";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users")
    public List<Customer> listUsers() {
        return customerService.listAllCustomers();
    }
}
