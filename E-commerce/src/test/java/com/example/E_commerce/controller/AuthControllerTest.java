package com.example.E_commerce.controller;

import com.example.E_commerce.dto.LoginRequestDTO;
import com.example.E_commerce.dto.RegisterRequestDTO;
import com.example.E_commerce.dto.AuthResponseDTO;
import com.example.E_commerce.service.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void testRegister() throws Exception {

        RegisterRequestDTO dto =
                new RegisterRequestDTO();

        dto.setFirstName("Thandabani");
        dto.setLastName("K");
        dto.setEmail("test@gmail.com");
        dto.setPassword("123456");

        when(authService.register(dto))
                .thenReturn(
                        "User Registered Successfully"
                );

        mockMvc.perform(post("/api/auth/register")
                        .contentType("application/json")
                        .content(objectMapper
                                .writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(content()
                        .string(
                                "User Registered Successfully"
                        ));
    }


    @Test
    void testLogin() throws Exception {

        LoginRequestDTO dto =
                new LoginRequestDTO();

        dto.setEmail("test@gmail.com");
        dto.setPassword("123456");

        AuthResponseDTO res =
                new AuthResponseDTO();

        res.setToken("mockToken");
        res.setRole("CUSTOMER");
        res.setUserId(1L);
        res.setEmail("test@gmail.com");

        when(authService.login(dto))
                .thenReturn(res);

        mockMvc.perform(post("/api/auth/login")
                        .contentType("application/json")
                        .content(objectMapper
                                .writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token")
                        .value("mockToken"))
                .andExpect(jsonPath("$.role")
                        .value("CUSTOMER"));
    }
}