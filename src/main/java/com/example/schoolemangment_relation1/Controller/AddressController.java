package com.example.schoolemangment_relation1.Controller;

import com.example.schoolemangment_relation1.API.ApiResponse;
import com.example.schoolemangment_relation1.DTO.AddressDTO;
import com.example.schoolemangment_relation1.Model.Address;
import com.example.schoolemangment_relation1.Model.Teacher;
import com.example.schoolemangment_relation1.Service.AddressService;
import com.example.schoolemangment_relation1.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/address")
@RequiredArgsConstructor
public class AddressController {


    private final AddressService addressService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllAddress(){
        return ResponseEntity.ok().body(addressService.gelAllAddress());
    }


    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid AddressDTO addressDTO){

        addressService.addAddress(addressDTO);
        return ResponseEntity.ok().body(new ApiResponse("The Address is added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAddress(@PathVariable Integer id , @RequestBody @Valid AddressDTO addressDTO){

        addressService.updateAddress(id , addressDTO);
        return ResponseEntity.ok().body(new ApiResponse("The Address is updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAddress(@PathVariable Integer id){

        addressService.deleteAddress(id);
        return ResponseEntity.ok().body(new ApiResponse("The Address is deleted successfully"));
    }

}
