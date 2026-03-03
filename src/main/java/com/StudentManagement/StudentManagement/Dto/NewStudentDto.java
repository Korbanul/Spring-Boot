package com.StudentManagement.StudentManagement.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class NewStudentDto {
    @NotNull(message = "Name is required")
    @Size(min = 3,max = 30,message = "Name must be between 3-30 charecter")
    private String name;

    @Email
    @NotNull(message = "Email is required")
    private String email;
}
