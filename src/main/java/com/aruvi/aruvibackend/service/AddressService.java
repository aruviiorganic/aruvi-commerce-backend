package com.aruvi.aruvibackend.service;

import com.aruvi.aruvibackend.dto.AddressRequest;
import com.aruvi.aruvibackend.dto.AddressResponse;
import com.aruvi.aruvibackend.entity.Address;
import com.aruvi.aruvibackend.entity.User;
import com.aruvi.aruvibackend.repository.AddressRepository;
import com.aruvi.aruvibackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.aruvi.aruvibackend.mapper.AddressMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public AddressResponse addAddress(AddressRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (Boolean.TRUE.equals(request.getIsDefault())) {
            List<Address> addresses = addressRepository.findByUser(user);

            for (Address address : addresses) {
                address.setIsDefault(false);
            }

            addressRepository.saveAll(addresses);
        }

        Address address = new Address();

        address.setFullName(request.getFullName());
        address.setMobileNumber(request.getMobileNumber());
        address.setAddressLine1(request.getAddressLine1());
        address.setAddressLine2(request.getAddressLine2());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPincode(request.getPincode());
        address.setCountry(request.getCountry());
        address.setIsDefault(request.getIsDefault());
        address.setUser(user);

        Address saved = addressRepository.save(address);

        return AddressMapper.toResponse(saved);
    }

    public List<AddressResponse> getMyAddresses(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return addressRepository.findByUser(user).stream()
                .map(AddressMapper::toResponse)
                .toList();
    }

    public void deleteAddress(Long id, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        if (!address.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }

        addressRepository.delete(address);
    }
}