package at.fhtw.swen.jpa.repositories;

import at.fhtw.swen.jpa.entities.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer> {
    List<Person> findByFirstName(String lastName);
    Optional<List<Person>> findByLastName(String firstName);
}
