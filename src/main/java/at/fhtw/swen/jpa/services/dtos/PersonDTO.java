package at.fhtw.swen.jpa.services.dtos;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class PersonDTO {

    // Simulates private setter by using package-private access
    @Setter
    private int id;

    private String salutation;
    private String firstName;
    private String lastName;

    // Address fields
    private String street;
    private String number;
    private String zipCode;
    private String city;
    private String country;

    // Company
    private String companyName;
}
