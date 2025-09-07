package com.example.brokage.security;

import com.example.brokage.config.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class JwtUtilTest {

    @Test
    void testGenerateAndValidateToken() {
        JwtUtil jwtUtil = new JwtUtil();

        UserDetails userDetails = User.withUsername("alice")
                .password("123")
                .authorities(Collections.emptyList())
                .build();

        String token = jwtUtil.generateToken(userDetails);

        assertNotNull(token);
        assertTrue(jwtUtil.validateToken(token, userDetails));
    }

    @Test
    void testExtractUsername() {
        JwtUtil jwtUtil = new JwtUtil();

        UserDetails userDetails = User.withUsername("bob")
                .password("pass")
                .authorities(Collections.emptyList())
                .build();

        String token = jwtUtil.generateToken(userDetails);

        String username = jwtUtil.extractUsername(token);

        assertEquals("bob", username);
    }
}
