package at.fhtw.swen.jpa.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.*;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @NotNull(message = "Username cannot be null")
    @NotBlank(message = "Username cannot be blank")
    @Size(min = 6, max = 20, message = "A valid username must contain more than 6 characters")
    private String username;

    @NotNull(message = "Password cannot be null")
    @NotBlank(message = "Password cannot be blank")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&-+=()]).{8,20}$", message = "Password must contain numbers, lowercase, uppercase and special characters. Minimum length 8 and maximum length 20 characters.")
    private String password;

    /*  The RegEx-Pattern for the password-check
        see https://www.geeksforgeeks.org/how-to-validate-a-password-using-regular-expressions-in-java/

        ^ represents starting character of the string.
        (?=.*[0-9]) represents a digit must occur at least once.
        (?=.*[a-z]) represents a lower case alphabet must occur at least once.
        (?=.*[A-Z]) represents an upper case alphabet that must occur at least once.
        (?=.*[@#$%^&-+=()] represents a special character that must occur at least once.
        .{8, 20} represents at least 8 characters and at most 20 characters.
        $ represents the end of the string.
     */

    @Email(message = "Email must be valid")
    private String email;
}
