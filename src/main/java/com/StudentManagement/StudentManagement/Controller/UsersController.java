package com.StudentManagement.StudentManagement.Controller;
import com.StudentManagement.StudentManagement.Dto.UsersLoginRequestDto;
import com.StudentManagement.StudentManagement.Dto.UsersLoginResponseDto;
import com.StudentManagement.StudentManagement.Dto.UsersSignUpRequestDto;
import com.StudentManagement.StudentManagement.Dto.UsersSignUpResponseDto;
import com.StudentManagement.StudentManagement.Security.UsersLoginService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class UsersController {

    private final UsersLoginService usersLoginService;
    @PostMapping("/login")
    public ResponseEntity<UsersLoginResponseDto> login(@RequestBody UsersLoginRequestDto usersLoginRequestDto){

        return ResponseEntity.ok(usersLoginService.Login(usersLoginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<UsersSignUpResponseDto> SignUp(@RequestBody @Valid UsersSignUpRequestDto usersSignupRequestDto){

        return ResponseEntity.ok(usersLoginService.SignUp(usersSignupRequestDto));
    }
}
