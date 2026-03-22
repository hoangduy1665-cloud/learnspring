package com.devteria.identity_service.dto.request;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.Period;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
//@Getter
//@Setter
public class UserCreationRequest {
    @Size(min = 3, message = "USERNAME_INVALID")
    String username;

    @Size(min = 8, message = "PASSWORD_INVALID")
    String password;
    String firstname;
    String lastname;
    LocalDate dob;
//    @AssertTrue(message = "User must be at least 18 years old")
//    public boolean isAdult() {
//        if(dob == null ) return false;
//        return Period.between(dob, LocalDate.now()).getYears() >= 18;
//    }

}
