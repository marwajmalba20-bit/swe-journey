package com.marwa.my.api;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    @Test
    void shouldGenerateAndValidateTokenSuccessfully() {
        // 1. Arrange (التجهيز)
        JwtService jwtService = new JwtService();
        UserDetails user = User.builder()
                .username("marwa@gmail.com")
                .password("dummyPassword")
                .roles("USER")
                .build();

        // 2. Act (التنفيذ)
        String token = jwtService.generateToken(user);

        // 3. Assert (التحقق)
        assertNotNull(token, "Token should not be null");
        assertEquals("marwa@gmail.com", jwtService.extractUsername(token), "Username should match");
        assertTrue(jwtService.isTokenValid(token, user), "Token should be valid");
    }
}