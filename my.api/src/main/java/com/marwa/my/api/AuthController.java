package com.marwa.my.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    // 1. دالة التسجيل
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        // نتأكد أن الإيميل غير مستخدم مسبقاً
        if(userRepository.findByEmail(user.getEmail()).isPresent()) {
            return "Email already in use!";
        }
        // نشفر الباسوورد ونحفظ المستخدم
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User registered successfully!";
    }

    // 2. دالة تسجيل الدخول وإنشاء التوكن
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        // التحقق من الإيميل والباسوورد
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword())
        );
        
        // إذا نجح، نجلب المستخدم ونصنع له توكن
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());
        return jwtService.generateToken(userDetails);
    }
}