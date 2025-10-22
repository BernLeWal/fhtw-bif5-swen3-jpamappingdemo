package at.fhtw.swen.jpa.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Company")
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"addresses","contacts","employees"})
@EqualsAndHashCode(exclude = {"addresses","contacts","employees"})
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotNull(message = "CompanyName cannot be null")
    @NotBlank(message = "CompanyName cannot be blank")
    @Size(min = 4, max = 200, message = "A valid CompanyName must contain more than 4 characters")
    private String companyName;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Address> addresses = new ArrayList<>();

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Contact> contacts = new ArrayList<>();

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Person> employees = new ArrayList<>();

    public Company(String companyName) {
        this.companyName = companyName;
    }
}
