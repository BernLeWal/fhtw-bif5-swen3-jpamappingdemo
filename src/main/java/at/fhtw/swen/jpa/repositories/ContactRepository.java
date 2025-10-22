package at.fhtw.swen.jpa.repositories;

import at.fhtw.swen.jpa.entities.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Integer> {
}

