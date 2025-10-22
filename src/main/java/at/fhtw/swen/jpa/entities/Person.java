package at.fhtw.swen.jpa.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "Person")
@Getter
@Setter
@NoArgsConstructor
@ToString
@EqualsAndHashCode
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String salutation;

    @NotNull(message = "Firstname cannot be null")
    @NotBlank(message = "Firstname cannot be blank")
    @Size(min = 2, max = 20, message = "A valid firstname must contain more than 2 characters")
    private String firstName;

    @NotNull(message = "Lastname cannot be null")
    @NotBlank(message = "Lastname cannot be blank")
    @Size(min = 2, max = 40, message = "A valid lastname must contain more than 2 characters")
    private String lastName;

    @OneToOne
    @JoinColumn(name = "address_id", referencedColumnName = "MyFunnyPrimaryKeyId")
    private Address address;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    public Person(String salutation, String firstName, String lastName) {
        this.salutation = salutation;
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
