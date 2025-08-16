package com.example.schoolemangment_relation1.Repository;

import com.example.schoolemangment_relation1.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository <Address , Integer> {
    Address findAddressesById(Integer id);
}
