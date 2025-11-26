package com.BlogApplication.DTO;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    @Email
    @NotNull(message="Email cannot be Null")
    private String email ;

    @NotNull(message = "Please Enter Your Name")
    private String name;

    @NotNull(message = "Mention Your Gender")
    private  String gender;

    @NotNull(message = "Your account needs Password")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @Min(value = 1, message = "Age must be greater than 0")
    private int age;
}
