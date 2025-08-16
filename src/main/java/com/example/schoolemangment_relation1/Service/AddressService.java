package com.example.schoolemangment_relation1.Service;

import com.example.schoolemangment_relation1.API.ApiException;
import com.example.schoolemangment_relation1.DTO.AddressDTO;
import com.example.schoolemangment_relation1.Model.Address;
import com.example.schoolemangment_relation1.Model.Teacher;
import com.example.schoolemangment_relation1.Repository.AddressRepository;
import com.example.schoolemangment_relation1.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class AddressService {




        private final AddressRepository addressRepository;
        private final TeacherRepository teacherRepository;

        public List<Address> gelAllAddress(){

            return addressRepository.findAll();
        }

        public void addAddress(AddressDTO addressDTO){
            Teacher teacher = teacherRepository.findTeacherById(addressDTO.getTeacherId());
            if(teacher==null){
                throw new ApiException("Teacher not found");

            }

            Address address =new Address(null ,addressDTO.getArea() ,addressDTO.getStreet() ,addressDTO.getBuildingNumber() , teacher);

            addressRepository.save(address);
        }

        public void updateAddress(Integer id ,AddressDTO addressDTO){

            Address oldAddress= addressRepository.findAddressesById(id);

            if(oldAddress==null){
                throw new ApiException("The Address not found");
            }

            oldAddress.setArea(addressDTO.getArea());
            oldAddress.setStreet(addressDTO.getStreet());
            oldAddress.setBuildingNumber(addressDTO.getBuildingNumber());

            addressRepository.save(oldAddress);

        }

    public void deleteAddress(Integer id) {
        Address address = addressRepository.findAddressesById(id);
        if (address == null) {
            throw new ApiException("The Address not found");
        }
        addressRepository.delete(address);
    }


    }


