package com.example.E_commerce.controller;

import com.example.E_commerce.entity.Address;
import com.example.E_commerce.service.AddressService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AddressController.class)
class AddressControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AddressService addressService;

    @Autowired
    private ObjectMapper objectMapper;

    Address address =
            Address.builder()
                    .id(1L)
                    .userId(10L)
                    .fullName("Thandabani")
                    .city("Chennai")
                    .build();


    @Test
    void testAddAddress() throws Exception {

        when(addressService.addAddress(address))
                .thenReturn(address);

        mockMvc.perform(post("/api/address/add")
                        .contentType("application/json")
                        .content(objectMapper
                                .writeValueAsString(address)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fullName")
                        .value("Thandabani"));
    }


    @Test
    void testMyAddress() throws Exception {

        when(addressService.getMyAddress(10L))
                .thenReturn(List.of(address));

        mockMvc.perform(
                        get("/api/address/my/10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].city")
                        .value("Chennai"));
    }


    @Test
    void testUpdateAddress() throws Exception {

        when(addressService
                .updateAddress(1L, address))
                .thenReturn(address);

        mockMvc.perform(put("/api/address/update/1")
                        .contentType("application/json")
                        .content(objectMapper
                                .writeValueAsString(address)))
                .andExpect(status().isOk());
    }


    @Test
    void testDeleteAddress() throws Exception {

        when(addressService.deleteAddress(1L))
                .thenReturn("Address Deleted");

        mockMvc.perform(
                        delete("/api/address/delete/1"))
                .andExpect(status().isOk());
    }
}