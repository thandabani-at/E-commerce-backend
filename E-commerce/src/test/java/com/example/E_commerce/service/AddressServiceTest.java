package com.example.E_commerce.service;

import com.example.E_commerce.entity.Address;
import com.example.E_commerce.repository.AddressRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AddressServiceTest {

    @Mock
    private AddressRepository addressRepo;

    @InjectMocks
    private AddressService addressService;

    Address address;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        address = Address.builder()
                .id(1L)
                .userId(10L)
                .fullName("Thandabani")
                .mobile("9876543210")
                .street("Main Road")
                .city("Chennai")
                .state("TN")
                .pincode("600001")
                .country("India")
                .build();
    }

    @Test
    void testAddAddress() {

        when(addressRepo.save(address))
                .thenReturn(address);

        Address saved =
                addressService.addAddress(address);

        assertNotNull(saved);
        assertEquals("Thandabani",
                saved.getFullName());
    }


    @Test
    void testGetMyAddress() {

        when(addressRepo.findByUserId(10L))
                .thenReturn(List.of(address));

        List<Address> list =
                addressService.getMyAddress(10L);

        assertEquals(1, list.size());
        assertEquals("Chennai",
                list.get(0).getCity());
    }


    @Test
    void testUpdateAddress() {

        Address newData = Address.builder()
                .fullName("Updated Name")
                .mobile("9999999999")
                .street("2nd Street")
                .city("Madurai")
                .state("TN")
                .pincode("625001")
                .country("India")
                .build();

        when(addressRepo.findById(1L))
                .thenReturn(Optional.of(address));

        when(addressRepo.save(any(Address.class)))
                .thenReturn(address);

        Address updated =
                addressService.updateAddress(1L, newData);

        assertEquals("Madurai",
                updated.getCity());
    }


    @Test
    void testDeleteAddress() {

        doNothing()
                .when(addressRepo)
                .deleteById(1L);

        String result =
                addressService.deleteAddress(1L);

        assertEquals("Address Deleted", result);
    }
}