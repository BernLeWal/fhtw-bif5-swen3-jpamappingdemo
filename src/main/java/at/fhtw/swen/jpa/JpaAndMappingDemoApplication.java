package at.fhtw.swen.jpa;

import at.fhtw.swen.jpa.repositories.CompanyRepository;
import at.fhtw.swen.jpa.repositories.PersonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.transaction.annotation.Transactional;

/**
 * see <a href="https://spring.io/guides/gs/accessing-data-jpa/">spring.io: Accessing Data with JPA</a>
 */
@SpringBootApplication
public class JpaAndMappingDemoApplication {

    private static final Logger log = LoggerFactory.getLogger(JpaAndMappingDemoApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(JpaAndMappingDemoApplication.class, args);
    }

    @Bean
    @Transactional
    public CommandLineRunner demo(PersonRepository personRepo, CompanyRepository companyRepo) {
        return (args) -> {
            log.info("===================================================");
            log.info("TODO: add your logic here...");

            // ...

            log.info("===================================================");
            log.info("bye.");
        };
    }
}
