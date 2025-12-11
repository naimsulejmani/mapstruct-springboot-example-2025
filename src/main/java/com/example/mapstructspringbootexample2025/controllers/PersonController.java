package com.example.mapstructspringbootexample2025.controllers;

import com.example.mapstructspringbootexample2025.dtos.PersonDto;
import com.example.mapstructspringbootexample2025.dtos.PersonListDto;
import com.example.mapstructspringbootexample2025.entities.PersonEntity;
import com.example.mapstructspringbootexample2025.mappers.PersonMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController // API  -> Restful API
@RequestMapping("/api/persons")
@RequiredArgsConstructor
public class PersonController {

    private final PersonMapper mapper;

    @GetMapping("/{id}")
    public PersonDto getPersonById(@PathVariable long id) {

        PersonEntity entity = new PersonEntity();
        entity.setId(id);
        entity.setFirstName("Naim");
        entity.setLastName("Sulejmani");
        entity.setBirthDate(LocalDate.of(1990, 1, 1));
        entity.setGender('M');
        entity.setEmail("naim.sulejmani@gmail.com");
        entity.setPhoneNumber("123456789");
        entity.setCity("Prishtina");
        entity.setAddress("123 Main St");
        entity.setCountry("Albania");
        entity.setZip("12345");

        PersonDto dto = mapper.toDto(entity);
        return dto;
    }

    @GetMapping("/{id}/list")
    public PersonListDto getPersonListDto(@PathVariable long id) {

        PersonEntity entity = new PersonEntity();
        entity.setId(id);
        entity.setFirstName("Naim");
        entity.setLastName("Sulejmani");
        entity.setBirthDate(LocalDate.of(1990, 12, 31));
        entity.setGender('M');
        entity.setEmail("naim.sulejmani@gmail.com");
        entity.setPhoneNumber("123456789");
        entity.setCity("Prishtina");
        entity.setAddress("123 Main St");
        entity.setCountry("Albania");
        entity.setZip("12345");

        PersonListDto dto = mapper.toPersonListDto(entity);
        return dto;
    }


}
