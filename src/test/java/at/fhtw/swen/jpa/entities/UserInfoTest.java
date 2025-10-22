package at.fhtw.swen.jpa.entities;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.fail;

@Slf4j
class UserInfoTest {
    @Test
    void username_and_password_valid() {
        // Arrange
        var userInfo = UserInfo.builder().username("username").password("ValidPwd1#").build();

        Validator validator;
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            // Act
            validator = factory.getValidator();

            Set<ConstraintViolation<UserInfo>> violations = validator.validate(userInfo);

            // Assert
            for (ConstraintViolation<UserInfo> violation : violations)
            {
                log.error(violation.getMessage());
                fail(violation.getMessage());
            }
        }
    }

    @Test
    void username_and_password_empty() {
        // Arrange
        var userInfo = UserInfo.builder().build();

        Validator validator;
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            // Act
            validator = factory.getValidator();

            var violations = validator.validate(userInfo);

            // Assert
            boolean usernameInvalid = false;
            boolean passwordInvalid = false;
            for (var violation : violations) {
                log.info(violation.getMessage());
                if (violation.getMessage().contains("Username"))
                    usernameInvalid = true;
                if (violation.getMessage().contains("Password"))
                    passwordInvalid = true;
            }
            if (!usernameInvalid || !passwordInvalid)
                fail("Validation should fail when username and password are empty");
        }
    }

    @Test
    void password_invalid() {
        // Arrange
        var userInfo = UserInfo.builder().username("username").password("1234").build();

        Validator validator;
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            // Act
            validator = factory.getValidator();

            var violations = validator.validate(userInfo);

            // Assert
            for (var violation : violations) {
                log.info(violation.getMessage());
                if (violation.getMessage().contains("Password"))
                    return;
            }
            fail("Validation should fail when password is invalid!");
        }
    }

}