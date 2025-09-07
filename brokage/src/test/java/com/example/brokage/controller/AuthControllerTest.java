package com.example.brokage.controller;

import com.example.brokage.config.JwtUtil;
import com.example.brokage.entity.Customer;
import com.example.brokage.repository.AssetRepository;
import com.example.brokage.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class AuthControllerTest {

    @Test
    void testLogin_success() throws Exception {
        AuthenticationManager authManager = Mockito.mock(AuthenticationManager.class);
        CustomerRepository customerRepository = Mockito.mock(CustomerRepository.class);
        AssetRepository assetRepository = Mockito.mock(AssetRepository.class);
        JwtUtil jwtUtil = Mockito.mock(JwtUtil.class);

        AuthController controller = new AuthController(authManager, customerRepository, assetRepository, jwtUtil);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                new User("alice", "pass", Collections.emptyList()), null, Collections.emptyList());
        when(authManager.authenticate(any())).thenReturn(authentication);
        when(jwtUtil.generateToken(any(User.class))).thenReturn("mock-jwt");

        mockMvc.perform(post("/auth/login")
                        .param("username", "alice")
                        .param("password", "pass"))
                .andExpect(status().isOk())
                .andExpect(content().string("mock-jwt"));
    }

    @Test
    void testRegister_success() throws Exception {
        AuthenticationManager authManager = Mockito.mock(AuthenticationManager.class);
        CustomerRepository customerRepository = Mockito.mock(CustomerRepository.class);
        AssetRepository assetRepository = Mockito.mock(AssetRepository.class);
        JwtUtil jwtUtil = Mockito.mock(JwtUtil.class);

        AuthController controller = new AuthController(authManager, customerRepository, assetRepository, jwtUtil);
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        Customer savedCustomer = new Customer();
        savedCustomer.setId(1L);
        savedCustomer.setUsername("bob");
        savedCustomer.setPassword("123");
        savedCustomer.setAdmin(false);

        when(customerRepository.save(any(Customer.class))).thenReturn(savedCustomer);

        mockMvc.perform(post("/auth/register")
                        .param("username", "bob")
                        .param("password", "123")
                        .param("isAdmin", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("bob"));
    }
}
