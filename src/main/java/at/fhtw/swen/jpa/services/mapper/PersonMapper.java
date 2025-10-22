package at.fhtw.swen.jpa.services.mapper;

import at.fhtw.swen.jpa.entities.Address;
import at.fhtw.swen.jpa.entities.Company;
import at.fhtw.swen.jpa.entities.Person;
import at.fhtw.swen.jpa.services.dtos.PersonDTO;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    PersonMapper INSTANCE = Mappers.getMapper(PersonMapper.class);

    // ---------------------------
    // Entity to DTO
    // ---------------------------
    @Mappings({
            @Mapping(source = "address.street", target = "street"),
            @Mapping(source = "address.number", target = "number"),
            @Mapping(source = "address.zipCode", target = "zipCode"),
            @Mapping(source = "address.city", target = "city"),
            @Mapping(source = "address.country", target = "country"),
            @Mapping(source = "company.companyName", target = "companyName")
    })
    PersonDTO toDto(Person person);

    List<PersonDTO> toDtoList(List<Person> people);

    // ---------------------------
    // DTO to Entity
    // ---------------------------
    @InheritInverseConfiguration(name = "toDto")
    @Mappings({
            @Mapping(target = "address", expression = "java(mapToAddress(dto))"),
            @Mapping(target = "company", expression = "java(mapToCompany(dto))")
    })
    Person toEntity(PersonDTO dto);

    List<Person> toEntityList(List<PersonDTO> dtoList);

    // ---------------------------
    // Manual mapping for nested objects
    // ---------------------------
    default Address mapToAddress(PersonDTO dto) {
        if (dto == null) return null;

        Address address = new Address();
        address.setStreet(dto.getStreet());
        address.setNumber(dto.getNumber());
        address.setZipCode(dto.getZipCode());
        address.setCity(dto.getCity());
        address.setCountry(dto.getCountry());
        return address;
    }

    default Company mapToCompany(PersonDTO dto) {
        if (dto == null || dto.getCompanyName() == null) return null;

        Company company = new Company();
        company.setCompanyName(dto.getCompanyName());
        return company;
    }
}
