package at.fhtw.swen.jpa.repositories;

import at.fhtw.swen.jpa.entities.Company;
import at.fhtw.swen.jpa.entities.Person;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace= AutoConfigureTestDatabase.Replace.NONE)
// This will work on a "real" database, so configure annother test-database so that the production-db won't be touched
@TestPropertySource(locations = "classpath:application-test.properties")
class CompanyRepositoryTest {

    @Autowired
    private PersonRepository personRepo;
    @Autowired
    private CompanyRepository companyRepo;

    private Company company1, company2;
    private Person person;

    @BeforeEach
    void setUp() {
        person = new Person("Frau", "Susi", "Sorglos");
        personRepo.save(person);
        company1 = new Company("Contoso 10");
        company2 = new Company("RasKeyTar");
        companyRepo.save(company1);
        companyRepo.save(company2);
    }

    @Test
    void findByName_shouldFindExisting() {
        var companies = companyRepo.findByCompanyNameIgnoreCase("raskeytar");
        assertNotNull( companies );
        assertEquals(company2, companies.get(0));
    }

    @Test
    void findByName_shouldNotFindUnexisting() {
        var companies = companyRepo.findByCompanyNameIgnoreCase("Amazon");
        assertEquals(0, companies.size());
    }

    @Test
    void findById_shouldFindExisting() {
        var company = companyRepo.findById(company2.getId());
        assertNotNull(company);
        assertTrue(company.isPresent());
        assertEquals(company2, company.get());
    }

    @Test
    void findById_shouldNotFindUnexisting() {
        var company = companyRepo.findById(12345);
        assertNotNull( company );
        assertFalse(company.isPresent());
    }

}