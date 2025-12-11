package com.example.mapstructspringbootexample2025.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonListDto {
    private Long id;
    private String fullName;
    private int age;
    private int yearOfBirth;
    private String fullAddress;
}
