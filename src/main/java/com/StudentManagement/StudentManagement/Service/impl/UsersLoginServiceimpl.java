package com.StudentManagement.StudentManagement.Service.impl;
import com.StudentManagement.StudentManagement.Dto.UsersLoginRequestDto;
import com.StudentManagement.StudentManagement.Dto.UsersLoginResponseDto;
import com.StudentManagement.StudentManagement.Dto.UsersSignUpRequestDto;
import com.StudentManagement.StudentManagement.Dto.UsersSignUpResponseDto;
import com.StudentManagement.StudentManagement.Entity.Users;
import com.StudentManagement.StudentManagement.Respository.UsersRepository;
import com.StudentManagement.StudentManagement.Security.JwtTokenGenarate;
import com.StudentManagement.StudentManagement.Security.UsersLoginService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UsersLoginServiceimpl implements UsersLoginService {
    private final ModelMapper modelMapper;
    private final JwtTokenGenarate jwtTokenGenarate;
    private final PasswordEncoder passwordEncoder;
//    UsersRepository usersRepository; Here we don't need to use UsersRepository Because
    // Spring Security will auto call AuthenticationManager and that will auto
    // UserDetailsService and -UserDetailsService already using  UsersRepository and implementing the
    //  findByUsername() method so here we just need to call AuthenticationManager and Authentication and
    // pass the username and password it will handle itself.

    private final UsersRepository usersRepository; //For Signup not for login
    private final AuthenticationManager authenticationManager;
    @Override
    public UsersLoginResponseDto Login(UsersLoginRequestDto usersLoginRequestDto) {

        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken( usersLoginRequestDto.getUsername(),
                        usersLoginRequestDto.getPassword()));

        Users users= (Users) authentication.getPrincipal();

        String Token= jwtTokenGenarate.GenerateJwtToken(users);
        return new UsersLoginResponseDto(users.getId(), Token);
    }

    @Override

    public UsersSignUpResponseDto SignUp(UsersSignUpRequestDto usersSignupRequestDto) {
        Users users=usersRepository.findByUsername(usersSignupRequestDto.getUsername()).orElse(null);
        if(users!=null){
            throw new IllegalArgumentException("User Already Exits");
        }
//        Users user=modelMapper.map(usersSignupRequestDto,Users.class);
        //Another way to convert
        Users user = Users.builder()
                .username(usersSignupRequestDto.getUsername())
                .password(passwordEncoder.encode(usersSignupRequestDto.getPassword()))
                .email(usersSignupRequestDto.getEmail())
                .build();
        user.setPassword(passwordEncoder.encode(usersSignupRequestDto.getPassword()));
        Users user1=usersRepository.save(user);


        return modelMapper.map(user1, UsersSignUpResponseDto.class);
    }
}
