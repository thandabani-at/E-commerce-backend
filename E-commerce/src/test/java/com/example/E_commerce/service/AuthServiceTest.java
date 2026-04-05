package com.example.E_commerce.service;

import com.example.E_commerce.config.JwtUtil;
import com.example.E_commerce.dto.LoginRequestDTO;
import com.example.E_commerce.dto.RegisterRequestDTO;
import com.example.E_commerce.entity.Role;
import com.example.E_commerce.entity.User;
import com.example.E_commerce.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthService authService;

    RegisterRequestDTO registerDTO;
    LoginRequestDTO loginDTO;
    User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        registerDTO = new RegisterRequestDTO();
        registerDTO.setFirstName("Thandabani");
        registerDTO.setLastName("K");
        registerDTO.setEmail("test@gmail.com");
        registerDTO.setPassword("123456");

        loginDTO = new LoginRequestDTO();
        loginDTO.setEmail("test@gmail.com");
        loginDTO.setPassword("123456");

        user = User.builder()
                .id(1L)
                .firstName("Thandabani")
                .lastName("K")
                .email("test@gmail.com")
                .password("encodedPass")
                .role(Role.CUSTOMER)
                .build();
    }


    @Test
    void testRegister() {

        when(passwordEncoder.encode("123456"))
                .thenReturn("encodedPass");

        when(userRepository.save(any(User.class)))
                .thenReturn(user);

        String result =
                authService.register(registerDTO);

        assertEquals(
                "User Registered Successfully",
                result
        );

        verify(userRepository, times(1))
                .save(any(User.class));
    }


    @Test
    void testLoginSuccess() {

        Authentication auth =
                mock(Authentication.class);

        when(authenticationManager.authenticate(
                any(UsernamePasswordAuthenticationToken.class)
        )).thenReturn(auth);

        when(auth.isAuthenticated())
                .thenReturn(true);

        when(userRepository.findByEmail(
                "test@gmail.com"))
                .thenReturn(Optional.of(user));

        when(jwtUtil.generateToken(
                "test@gmail.com"))
                .thenReturn("mockToken");

        var response =
                authService.login(loginDTO);

        assertEquals("mockToken",
                response.getToken());

        assertEquals("CUSTOMER",
                response.getRole());
    }


    @Test
    void testLoginFail() {

        Authentication auth =
                mock(Authentication.class);

        when(authenticationManager.authenticate(
                any(UsernamePasswordAuthenticationToken.class)
        )).thenReturn(auth);

        when(auth.isAuthenticated())
                .thenReturn(false);

        assertThrows(RuntimeException.class, () ->
                authService.login(loginDTO)
        );
    }
}