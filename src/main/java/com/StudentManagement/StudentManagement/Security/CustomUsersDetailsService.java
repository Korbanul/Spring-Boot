package com.StudentManagement.StudentManagement.Security;

import com.StudentManagement.StudentManagement.Respository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service  //It is a Service this file should place inside Service folder but It's a Security File so Palced Inside Security Folder
@RequiredArgsConstructor
public class CustomUsersDetailsService implements UserDetailsService {
    final private UsersRepository usersRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        return  usersRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }
}
