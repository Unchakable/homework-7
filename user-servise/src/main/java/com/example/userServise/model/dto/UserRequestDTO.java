package com.example.userServise.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestDTO {
    @NotBlank(message = "Username is required")
    private String userName;
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    private String email;
    @Positive
    private int age;
}
