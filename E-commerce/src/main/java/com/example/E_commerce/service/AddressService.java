package com.example.E_commerce.service;

import com.example.E_commerce.entity.Address;
import com.example.E_commerce.repository.AddressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepo;


    public Address addAddress(Address address) {
        return addressRepo.save(address);
    }


    public List<Address> getMyAddress(Long userId) {
        return addressRepo.findByUserId(userId);
    }


    public Address updateAddress(Long id, Address newData) {

        Address old =
                addressRepo.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Address not found"));

        old.setFullName(newData.getFullName());
        old.setMobile(newData.getMobile());
        old.setStreet(newData.getStreet());
        old.setCity(newData.getCity());
        old.setState(newData.getState());
        old.setPincode(newData.getPincode());
        old.setCountry(newData.getCountry());

        return addressRepo.save(old);
    }


    public String deleteAddress(Long id) {
        addressRepo.deleteById(id);
        return "Address Deleted";
    }
}