package com.example.brokage.controller;

import com.example.brokage.config.JwtUtil;
import com.example.brokage.entity.Asset;
import com.example.brokage.entity.Customer;
import com.example.brokage.repository.AssetRepository;
import com.example.brokage.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final CustomerRepository customerRepository;
    private final AssetRepository assetRepository;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        if (auth.isAuthenticated()) {
            UserDetails user = (UserDetails) auth.getPrincipal();
            return jwtUtil.generateToken(user);
        }
        throw new RuntimeException("Geçersiz kullanıcı veya şifre");
    }

    @PostMapping("/register")
    public Customer register(@RequestParam String username,
                             @RequestParam String password,
                             @RequestParam(defaultValue = "false") boolean isAdmin) {
        Customer c = Customer.builder()
                .username(username)
                .password(password)
                .isAdmin(isAdmin)
                .build();

        Customer saved = customerRepository.save(c);
        System.out.println("Yeni müşteri kaydedildi: " + saved.getId());

        Asset tryAsset = Asset.builder()
                .customer(saved)
                .assetName("TRY")
                .size(10000.0)
                .usableSize(10000.0)
                .build();

        assetRepository.saveAndFlush(tryAsset);
        System.out.println("TRY asset eklendi user: " + saved.getUsername());

        return saved;
    }
}
