package com.StudentManagement.StudentManagement.Security;

import com.StudentManagement.StudentManagement.Entity.Users;
import com.StudentManagement.StudentManagement.Respository.UsersRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtTokenAuthFilter extends OncePerRequestFilter {
    private final JwtTokenGenarate jwtTokenGenarate;
    private final UsersRepository usersRepository;
    private final HandlerExceptionResolver handlerExceptionResolver;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            log.info("Incoming request{}", request.getRequestURI());

            final String requestTokenHeader = request.getHeader("Authorization");

            if (requestTokenHeader == null || !requestTokenHeader.startsWith("Bearer")) {
                filterChain.doFilter(request, response);
                return;
            }

            String Token = requestTokenHeader.split("Bearer ")[1];//Must Put a space after Bearer_

            String Username = jwtTokenGenarate.getUsernameFromToken(Token);

            if (Username != null || SecurityContextHolder.getContext().getAuthentication() == null) {
                final Users user = usersRepository.findByUsername(Username).orElseThrow();
                UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());//Here Calling the getAuthorities() function Adding Roles into Spring Security.
                SecurityContextHolder.getContext().setAuthentication(token);

            }
            filterChain.doFilter(request, response);

        } catch (Exception ex) {
            handlerExceptionResolver.resolveException(request, response, null, ex);
        }

    }
}
