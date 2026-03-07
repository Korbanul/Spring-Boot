package com.StudentManagement.StudentManagement.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class UsersSignUpRequestDto {
    @NotNull(message = "Name is required")
    @Size(min = 3, max = 30, message = "Name must be between 3-30 charecter")
    private String username;
    @Email
    @NotNull(message = "Email is Required")
    private String email;
    private String password;


}
