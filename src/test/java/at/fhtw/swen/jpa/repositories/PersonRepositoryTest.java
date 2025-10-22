package at.fhtw.swen.jpa.repositories;

import at.fhtw.swen.jpa.entities.Person;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace= AutoConfigureTestDatabase.Replace.ANY)
// This will replace the external database, by an in-memory db (default)
// --> Nothing will be written into a real database
class PersonRepositoryTest {

    @Autowired
    private PersonRepository repo;

    private Person person1;
    private Person person2;

    @BeforeEach
    void setUp() {
        person1 = new Person("Herr", "Rudi", "Ratlos");
        person1 = repo.save(person1);
        person2 = new Person("Frau", "Susi", "Sorglos");
        person2 = repo.save(person2);
    }

    @Test
    void findById() {
        var actualAuthor = repo.findById(person1.getId());
        assertNotNull(actualAuthor);
        assertTrue(actualAuthor.isPresent());
        assertEquals(person1, actualAuthor.get());
    }

    @Test
    void findById_notfound() {
        var notFoundActor = repo.findById(-1);
        assertNotNull(notFoundActor);
        assertFalse( notFoundActor.isPresent() );
    }

    @Test
    void findByLastName() {
        var actualPersons = repo.findByLastName("Sorglos");
        assertNotNull(actualPersons);
        assertTrue(actualPersons.isPresent());
        assertEquals(person2.getFirstName(), actualPersons.get().getFirst().getFirstName());
        assertEquals(person2.getLastName(), actualPersons.get().getLast().getLastName());

        actualPersons = repo.findByLastName("Unknown");
        assertNotNull(actualPersons);
        assertTrue(actualPersons.isPresent());
        assertTrue(actualPersons.get().isEmpty());
    }
}