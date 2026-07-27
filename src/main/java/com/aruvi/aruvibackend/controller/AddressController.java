package com.aruvi.aruvibackend.controller;

import com.aruvi.aruvibackend.dto.AddressRequest;
import com.aruvi.aruvibackend.dto.AddressResponse;
import com.aruvi.aruvibackend.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public AddressResponse addAddress(@RequestBody AddressRequest request,
                                      Authentication authentication) {

        return addressService.addAddress(request, authentication.getName());
    }

    @GetMapping
    public List<AddressResponse> getMyAddresses(Authentication authentication) {

        return addressService.getMyAddresses(authentication.getName());
    }

    @DeleteMapping("/{id}")
    public String deleteAddress(@PathVariable Long id,
                                Authentication authentication) {

        addressService.deleteAddress(id, authentication.getName());

        return "Address deleted successfully";
    }
}