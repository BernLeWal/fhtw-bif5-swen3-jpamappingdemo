package at.fhtw.swen.jpa.services.mapper;

import at.fhtw.swen.jpa.entities.Address;
import at.fhtw.swen.jpa.entities.Company;
import at.fhtw.swen.jpa.entities.Person;
import at.fhtw.swen.jpa.services.dtos.PersonDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PersonMapperTest {

    private PersonMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = PersonMapper.INSTANCE;
    }

    @Test
    void testToDto() {
        Address address = new Address();
        address.setStreet("Hoechstaedtplatz");
        address.setNumber("6");
        address.setZipCode("1200");
        address.setCity("Vienna");
        address.setCountry("Austria");

        Company company = new Company();
        company.setCompanyName("UAS Technikum Wien");

        Person person = new Person();
        person.setId(1);
        person.setSalutation("Mrs.");
        person.setFirstName("Susi");
        person.setLastName("Sorglos");
        person.setAddress(address);
        person.setCompany(company);

        PersonDTO dto = mapper.toDto(person);

        assertEquals(1, dto.getId());
        assertEquals("Mrs.", dto.getSalutation());
        assertEquals("Susi", dto.getFirstName());
        assertEquals("Sorglos", dto.getLastName());
        assertEquals("Hoechstaedtplatz", dto.getStreet());
        assertEquals("6", dto.getNumber());
        assertEquals("1200", dto.getZipCode());
        assertEquals("Vienna", dto.getCity());
        assertEquals("Austria", dto.getCountry());
        assertEquals("UAS Technikum Wien", dto.getCompanyName());
    }

    @Test
    void testToEntity() {
        PersonDTO dto = new PersonDTO();
        dto.setId(10);
        dto.setSalutation("Mr.");
        dto.setFirstName("Rudi");
        dto.setLastName("Ratlos");
        dto.setStreet("Hoechstaedtplatz");
        dto.setNumber("6");
        dto.setZipCode("1200");
        dto.setCity("Vienna");
        dto.setCountry("Austria");
        dto.setCompanyName("UAS Technikum Wien");

        Person entity = mapper.toEntity(dto);

        assertEquals(10, entity.getId());
        assertEquals("Mr.", entity.getSalutation());
        assertEquals("Rudi", entity.getFirstName());
        assertEquals("Ratlos", entity.getLastName());

        assertNotNull(entity.getAddress());
        assertEquals("Hoechstaedtplatz", entity.getAddress().getStreet());
        assertEquals("6", entity.getAddress().getNumber());
        assertEquals("1200", entity.getAddress().getZipCode());
        assertEquals("Vienna", entity.getAddress().getCity());
        assertEquals("Austria", entity.getAddress().getCountry());

        assertNotNull(entity.getCompany());
        assertEquals("UAS Technikum Wien", entity.getCompany().getCompanyName());
    }

    @Test
    void testToDtoList() {
        Person p1 = new Person();
        p1.setId(1);
        p1.setFirstName("A");
        p1.setAddress(new Address());
        p1.getAddress().setCity("City1");

        Person p2 = new Person();
        p2.setId(2);
        p2.setFirstName("B");
        p2.setAddress(new Address());
        p2.getAddress().setCity("City2");

        List<PersonDTO> dtoList = mapper.toDtoList(List.of(p1, p2));
        assertEquals(2, dtoList.size());
        assertEquals("City1", dtoList.get(0).getCity());
        assertEquals("City2", dtoList.get(1).getCity());
    }

    @Test
    void testToEntityList() {
        PersonDTO dto1 = new PersonDTO();
        dto1.setId(11);
        dto1.setFirstName("Alpha");
        dto1.setCity("Linz");

        PersonDTO dto2 = new PersonDTO();
        dto2.setId(12);
        dto2.setFirstName("Beta");
        dto2.setCity("Graz");

        List<Person> entityList = mapper.toEntityList(List.of(dto1, dto2));
        assertEquals(2, entityList.size());
        assertEquals("Linz", entityList.get(0).getAddress().getCity());
        assertEquals("Graz", entityList.get(1).getAddress().getCity());
    }

    @Test
    void testNullAndPartialMappings() {
        // null input
        assertNull(mapper.toDto(null));
        assertNull(mapper.toEntity(null));
        assertNull(mapper.toDtoList(null));
        assertNull(mapper.toEntityList(null));

        // empty DTO
        PersonDTO emptyDto = new PersonDTO();
        Person entity = mapper.toEntity(emptyDto);
        assertNotNull(entity);
        assertNotNull(entity.getAddress());
        assertNull(entity.getCompany());
    }
}
