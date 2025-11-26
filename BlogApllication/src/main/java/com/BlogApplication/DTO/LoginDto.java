package com.BlogApplication.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginDto {

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email cannot be blank")
    @NotNull(message = "Email is required")
    private String email;

    @NotBlank(message = "Password cannot be blank")
    @NotNull(message = "Password is required")
    private String password;
}

