package com.marwa.my.api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    // 1. تزييف (Mock) المستودع والمشفر
    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    // 2. حقن الـ Mocks داخل الكلاس الذي نختبره
    @InjectMocks
    private AuthController authController;

    @Test
    void shouldReturnErrorWhenEmailAlreadyExists() {
        // Arrange (التجهيز)
        User existingUser = new User("Marwa", "marwa@gmail.com", "encodedPassword");
        
        // نخبر الـ Mock: "إذا تم البحث عن هذا الإيميل، أرجع هذا المستخدم"
        when(userRepository.findByEmail("marwa@gmail.com")).thenReturn(Optional.of(existingUser));

        // Act (التنفيذ)
        User newUser = new User("Marwa2", "marwa@gmail.com", "newPassword");
        String response = authController.register(newUser);

        // Assert (التحقق)
        assertEquals("Email already in use!", response, "Should return error message");
    }
}