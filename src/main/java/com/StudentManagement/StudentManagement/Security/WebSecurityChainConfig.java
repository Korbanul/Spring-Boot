package com.StudentManagement.StudentManagement.Security;

import com.StudentManagement.StudentManagement.Entity.Type.PermissonTypes;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

import static com.StudentManagement.StudentManagement.Entity.Type.PermissonTypes.*;

@Configuration
@RequiredArgsConstructor
public class WebSecurityChainConfig {

    private final PasswordEncoder passwordEncoder;
    private final JwtTokenAuthFilter jwtTokenAuthFilter;
    private final HandlerExceptionResolver handlerExceptionResolver;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .csrf(httpSecurityCsrfConfigurer -> httpSecurityCsrfConfigurer.disable())
                .sessionManagement(sessionConfig -> sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                                .requestMatchers("/students/public/**", "/auth/**").permitAll()

//                                        .anyRequest().authenticated()
                                .requestMatchers("/students/admin/**").hasRole("ADMIN")
                                .requestMatchers("/students/teacher/**").hasRole("TEACHER")
//                                        .requestMatchers("/doctor/**").hasRole("DOCTOR")
                                .requestMatchers("/doctor/**").hasAnyAuthority(APPOINTMENT_READ.getPermission(), APPOINTMENT_DELETE.getPermission(), APPOINTMENT_WRITE.getPermission()) //must use getPermission()not .name()
                                .requestMatchers("/admin/**").hasRole("ADMIN")
//                        .requestMatchers("/students/**").permitAll()
                )
                .addFilterBefore(jwtTokenAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .exceptionHandling(exceptionHandling ->//for access denied exception handling
                        exceptionHandling.accessDeniedHandler((request, response, accessDeniedException) -> {
                            handlerExceptionResolver.resolveException(request, response, null, accessDeniedException);
                        })
                );

//                .formLogin(Customizer.withDefaults());
        return httpSecurity.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

//    @Bean
//    public UserDetailsService userDetailsService(){
//        UserDetails user1= User.withUsername("s").password(passwordEncoder.encode("s")).roles("ADMIN").build();
//        UserDetails user2= User.withUsername("t").password(passwordEncoder.encode("t")).roles("TEACHER").build();
//
//
//        return new InMemoryUserDetailsManager(user1,user2);
//    }
}



