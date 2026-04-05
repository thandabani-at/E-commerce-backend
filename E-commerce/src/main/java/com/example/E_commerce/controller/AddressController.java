package com.example.E_commerce.controller;

import com.example.E_commerce.entity.Address;
import com.example.E_commerce.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/address")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AddressController {

    private final AddressService addressService;


    @PostMapping("/add")
    public Address add(@RequestBody Address address) {
        return addressService.addAddress(address);
    }


    @GetMapping("/my/{userId}")
    public List<Address> myAddress(
            @PathVariable Long userId) {

        return addressService.getMyAddress(userId);
    }


    @PutMapping("/update/{id}")
    public Address update(
            @PathVariable Long id,
            @RequestBody Address address) {

        return addressService.updateAddress(id, address);
    }


    @DeleteMapping("/delete/{id}")
    public String delete(
            @PathVariable Long id) {

        return addressService.deleteAddress(id);
    }
}