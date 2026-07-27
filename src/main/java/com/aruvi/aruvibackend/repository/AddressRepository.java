package com.aruvi.aruvibackend.repository;

import com.aruvi.aruvibackend.entity.Address;
import com.aruvi.aruvibackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AddressRepository extends JpaRepository<Address, Long> {

    List<Address> findByUser(User user);

    Address findByUserAndIsDefaultTrue(User user);
}