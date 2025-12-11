package com.example.mapstructspringbootexample2025.mappers;

import com.example.mapstructspringbootexample2025.dtos.PersonDto;
import com.example.mapstructspringbootexample2025.dtos.PersonListDto;
import com.example.mapstructspringbootexample2025.entities.PersonEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;

import java.time.LocalDate;
import java.time.Period;


@Mapper(componentModel = "spring")
public interface PersonMapper extends BaseMapper<PersonEntity, PersonDto> {

    @Mappings({
            @Mapping(target = "name", source = "firstName"),
            @Mapping(target = "surname", source = "lastName"),
            @Mapping(target = "emailAddress", source = "email"),
            @Mapping(target = "id", ignore = true)
    }
    )
    @Override
    PersonDto toDto(PersonEntity entity);

    @Mapping(target = "fullName", source = ".", qualifiedByName = "fullName")
    @Mapping(target = "yearOfBirth", source = "birthDate", qualifiedByName = "yearOfBirth")
    @Mapping(target = "fullAddress", source = ".", qualifiedByName = "fullAddress")
    @Mapping(target = "age", source = "birthDate", qualifiedByName = "getAge")
    PersonListDto toPersonListDto(PersonEntity entity);

    @Named("getAge")
    default int getAge(LocalDate birthdate) {
        return Period.between(birthdate, LocalDate.now()).getYears();
    }

    @Named("fullName")
    default String fullName(PersonEntity entity) {
        return entity.getFirstName() + " " + entity.getLastName();
    }

    @Named("yearOfBirth")
    default int yearOfBirth(LocalDate birthdate) {
        return birthdate.getYear();
    }

    @Named("fullAddress")
    default String fullAddress(PersonEntity entity) {
        return entity.getCity() + ", " + entity.getAddress() + ", "
                + entity.getCountry() + ", " + entity.getZip();
    }

}
