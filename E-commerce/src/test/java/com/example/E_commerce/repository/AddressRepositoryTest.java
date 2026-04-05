package com.example.E_commerce.repository;

import com.example.E_commerce.entity.Address;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AddressRepositoryTest {

    @Autowired
    private AddressRepository addressRepository;

    @Test
    void testFindByUserId() {


        Address addr1 = Address.builder()
                .userId(1L)
                .fullName("Thandabani")
                .mobile("9999999999")
                .street("Street 1")
                .city("pmv")
                .state("TN")
                .pincode("622407")
                .country("India")
                .build();

        Address addr2 = Address.builder()
                .userId(1L)
                .fullName("Afreen vashima")
                .mobile("8888888888")
                .street("Street 2")
                .city("pmv")
                .state("TN")
                .pincode("622407")
                .country("India")
                .build();

        addressRepository.save(addr1);
        addressRepository.save(addr2);


        List<Address> result =
                addressRepository.findByUserId(1L);


        assertEquals(2, result.size());
        assertEquals("Thandabani",
                result.get(0).getFullName());
    }
}