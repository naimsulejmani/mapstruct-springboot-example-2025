package com.example.mapstructspringbootexample2025.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonDto {
    private Long id;

    private String name;
    private String surname;

    private LocalDate birthDate;
    private char gender;
    private String emailAddress;
    private String phoneNumber;

    // give me some attributes city, address, country, zip, etc
    private String city;
    private String address;
    private String country;
    private String zip;
}
