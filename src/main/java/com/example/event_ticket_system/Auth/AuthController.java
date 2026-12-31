package com.example.event_ticket_system.Auth;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController

public class AuthController {

    private final AuthService authService;

        public AuthController(AuthService authService){
            this.authService = authService;
        }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO){
        String token = authService.authenticate(loginRequestDTO).orElseThrow(() -> new BadCredentialsException("Invalid login."));


        return ResponseEntity.ok(new LoginResponseDTO(token));

    }

}
