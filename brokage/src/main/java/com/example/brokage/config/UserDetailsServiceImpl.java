package com.example.brokage.config;

import com.example.brokage.entity.Customer;
import com.example.brokage.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final CustomerRepository customerRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Customer customer = customerRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Kullanıcı bulunamadı"));

        String role = customer.isAdmin() ? "ADMIN" : "USER";

        return User.builder()
                .username(customer.getUsername())
                .password(customer.getPassword())
                .roles(role)
                .build();
    }
}
