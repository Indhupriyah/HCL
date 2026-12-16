
package com.campusloop.controller;

import com.campusloop.dto.RegisterRequest;
import com.campusloop.dto.RegisterResponse;
import com.campusloop.dto.LoginRequest;
import com.campusloop.dto.LoginResponse;
import com.campusloop.entity.Student;
import com.campusloop.service.AuthService;

import jakarta.validation.Valid;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.csrf.CsrfToken;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final SecurityContextRepository contextRepository;

    public AuthController(
            AuthService authService,
            SecurityContextRepository contextRepository) {

        this.authService = authService;
        this.contextRepository = contextRepository;
    }

    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken token) {
        return token;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        RegisterResponse response =
                authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request,
            HttpServletRequest httpRequest,
            HttpServletResponse httpResponse) {

        Student student = authService.authenticate(request);

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                    student.getEmail(),
                    null,
                    List.of(
                        new SimpleGrantedAuthority(
                            "ROLE_" + student.getRole().name()
                        )
                    )
                );

        // Create or renew session after authentication
        httpRequest.getSession(true);
        httpRequest.changeSessionId();

        SecurityContext context =
                SecurityContextHolder.createEmptyContext();

        context.setAuthentication(authentication);

        SecurityContextHolder.setContext(context);

        contextRepository.saveContext(
            context,
            httpRequest,
            httpResponse
        );

        return ResponseEntity.ok(
            authService.createLoginResponse(
                student,
                "Login successful"
            )
        );
    }

    @GetMapping("/me")
    public ResponseEntity<LoginResponse> me(
            Authentication authentication) {

        return ResponseEntity.ok(
            authService.getCurrentStudent(
                authentication.getName()
            )
        );
    }
}
