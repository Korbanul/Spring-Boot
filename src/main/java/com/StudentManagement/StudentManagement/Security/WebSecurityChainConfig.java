package com.StudentManagement.StudentManagement.Security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class WebSecurityChainConfig {

    private final PasswordEncoder passwordEncoder;
    private final JwtTokenAuthFilter jwtTokenAuthFilter;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity
                        .csrf(httpSecurityCsrfConfigurer ->httpSecurityCsrfConfigurer.disable() )
                        .sessionManagement(sessionConfig->sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS) )
                        .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/students/public/**","/auth/**").permitAll()
                                        .anyRequest().authenticated()
//                        .requestMatchers("/students/admin/**").hasRole("ADMIN")
//                        .requestMatchers("/students/teacher/**").hasRole("TEACHER")
//                        .requestMatchers("/students/**").permitAll()
                ).addFilterBefore(jwtTokenAuthFilter, UsernamePasswordAuthenticationFilter.class);
//                .formLogin(Customizer.withDefaults());
        return httpSecurity.build();
    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)throws Exception{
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



