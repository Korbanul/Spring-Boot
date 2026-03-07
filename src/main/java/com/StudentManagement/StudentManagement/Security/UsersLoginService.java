package com.StudentManagement.StudentManagement.Security;

import com.StudentManagement.StudentManagement.Dto.UsersLoginRequestDto;
import com.StudentManagement.StudentManagement.Dto.UsersLoginResponseDto;
import com.StudentManagement.StudentManagement.Dto.UsersSignUpRequestDto;
import com.StudentManagement.StudentManagement.Dto.UsersSignUpResponseDto;
import org.springframework.stereotype.Service;

@Service

public interface UsersLoginService {
    UsersLoginResponseDto Login(UsersLoginRequestDto usersLoginRequestDto);

    UsersSignUpResponseDto SignUp(UsersSignUpRequestDto usersSignupRequestDto);
}
