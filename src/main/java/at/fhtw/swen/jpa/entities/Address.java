package at.fhtw.swen.jpa.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Adresses")
@Getter
@Setter
@NoArgsConstructor
public class Address {

    @Id
    @Column(name = "MyFunnyPrimaryKeyId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int myFunnyPrimaryKeyId;

    @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String street;

    private String number;

    private String zipCode;

    private String city;

    private String country;

    @ManyToOne(optional = false)
    @JoinColumn(name = "company_id")
    private Company company;
}
