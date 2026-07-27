package com.aruvi.aruvibackend.mapper;

import com.aruvi.aruvibackend.dto.AddressResponse;
import com.aruvi.aruvibackend.entity.Address;

public class AddressMapper {

    private AddressMapper() {
        // Prevent instantiation
    }

    public static AddressResponse toResponse(Address address) {

        return new AddressResponse(
                address.getId(),
                address.getFullName(),
                address.getMobileNumber(),
                address.getAddressLine1(),
                address.getAddressLine2(),
                address.getCity(),
                address.getState(),
                address.getPincode(),
                address.getCountry(),
                address.getIsDefault()
        );
    }
}