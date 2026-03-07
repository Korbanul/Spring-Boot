package com.StudentManagement.StudentManagement.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.security.PublicKey;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsersLoginResponseDto {
    private Long id;
    private String jwttoken;

}
