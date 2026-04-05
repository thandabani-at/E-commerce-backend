package com.example.E_commerce.service;

import com.example.E_commerce.config.JwtUtil;
import com.example.E_commerce.dto.AuthResponseDTO;
import com.example.E_commerce.dto.LoginRequestDTO;
import com.example.E_commerce.dto.RegisterRequestDTO;
import com.example.E_commerce.entity.Role;
import com.example.E_commerce.entity.User;
import com.example.E_commerce.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;





    public String register(RegisterRequestDTO dto) {

        User user = new User();

        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());


        user.setPassword(
                passwordEncoder.encode(
                        dto.getPassword()
                )
        );


        user.setRole(Role.CUSTOMER);

        userRepository.save(user);

        return "User Registered Successfully";
    }





    public AuthResponseDTO login(LoginRequestDTO dto) {


        if (dto.getEmail().equals("admin@gmail.com")) {

            if (!dto.getPassword().equals("admin123")) {
                throw new RuntimeException("Invalid Admin Credentials");
            }
        }


        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                dto.getEmail(),
                                dto.getPassword()
                        )
                );

        if (authentication.isAuthenticated()) {

            User user = userRepository
                    .findByEmail(dto.getEmail())
                    .orElseThrow(() ->
                            new RuntimeException("User not found")
                    );

            String token =
                    jwtUtil.generateToken(
                            dto.getEmail()
                    );

            AuthResponseDTO res =
                    new AuthResponseDTO();

            res.setToken(token);
            res.setRole(user.getRole().name());
            res.setUserId(user.getId());
            res.setEmail(user.getEmail());

            return res;

        } else {
            throw new RuntimeException("Invalid login");
        }
    }
    }
