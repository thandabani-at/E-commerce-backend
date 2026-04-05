package com.example.E_commerce.controller;


import com.example.E_commerce.dto.AuthResponseDTO;
import com.example.E_commerce.dto.LoginRequestDTO;
import com.example.E_commerce.dto.RegisterRequestDTO;
import com.example.E_commerce.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequestDTO dto) {
        return authService.register(dto);
    }

    @PostMapping("/login")
    public AuthResponseDTO login(
            @RequestBody LoginRequestDTO dto) {

        return authService.login(dto);
    }
}