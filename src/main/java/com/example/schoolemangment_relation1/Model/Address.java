package com.example.schoolemangment_relation1.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Address {

    @Id
    private Integer id;


    @NotEmpty(message = "The area must not be empty")
    @Column(columnDefinition = "varchar (50) not null")
    private String area;

    @NotEmpty(message = "The Street must not be empty")
    @Column(columnDefinition = "varchar (50) not null")
    private String street;

    @NotNull(message = "The Building Number must not be empty")
    @Column(columnDefinition = "int not null")
    private Integer buildingNumber;

    @OneToOne
    @MapsId
    @JsonIgnore
    private Teacher teacher;

}
