package at.fhtw.swen.jpa;

import at.fhtw.swen.jpa.entities.Company;
import at.fhtw.swen.jpa.entities.Person;
import at.fhtw.swen.jpa.repositories.CompanyRepository;
import at.fhtw.swen.jpa.repositories.PersonRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
@Slf4j
class JpaAndMappingDemoApplicationTests {

    @Autowired
    private PersonRepository personRepo;
    @Autowired
    private CompanyRepository companyRepo;

    @Test
    void contextLoads() {
    }

    @Test
    @Transactional
    public void demo() {
        log.info("===================================================");
        log.info("Entities:");
        // save a few persons
        Person bernhard = new Person("Herr", "Bernhard", "Mustermann");
        bernhard = personRepo.save(bernhard);
        log.info(bernhard.toString());

        Person susi = new Person("Frau", "Susi", "Sorglos");
        susi = personRepo.save(susi);
        log.info(susi.toString());

        // fetch all persons
        Person firstPerson = null;
        log.info("----------------------------");
        log.info("Persons found with findAll():");
        for (Person author : personRepo.findAll()) {
            if (firstPerson == null)
                firstPerson = author;
            log.info("    {}", author.toString());
        }

        // save a few companies
        // ATTENTION: Take care of the order of the save operations!
        Company raskeytar = new Company("Raskeytar");
        raskeytar = companyRepo.save(raskeytar);
        bernhard.setCompany(raskeytar);
        raskeytar.getEmployees().add(bernhard);
        bernhard = personRepo.save(bernhard);
        raskeytar = companyRepo.save(raskeytar);

        // ATTENTION: Take care of the order of the save operations!
        Company contoso10 = new Company("Contoso 10");
        contoso10 = companyRepo.save(contoso10);
        susi.setCompany(contoso10);
        contoso10.getEmployees().add(susi);
        susi = personRepo.save(susi);
        contoso10 = companyRepo.save(contoso10);


        // fetch all companies
        Person secondPerson = null;
        log.info("--------------------------");
        log.info("Companys found with findAll():");
        for (Company company : companyRepo.findAll()) {
            log.info("    {}", company.toString());
            if (company.getEmployees()!=null && !company.getEmployees().isEmpty()) {
                secondPerson = company.getEmployees().getFirst();
                break;
            }
        }

        log.info("firstPerson ={}, hashCode={}", firstPerson, Objects.requireNonNull(firstPerson).hashCode());
        log.info("secondPerson={}, hashCode={}", secondPerson, Objects.requireNonNull(secondPerson).hashCode());

        log.info("===================================================");
        log.info("bye.");

    }


}
