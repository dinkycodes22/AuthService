package com.dinkycodes.controller;

import com.dinkycodes.DTO.TokenGenerationRequest;
import com.dinkycodes.DTO.TokenRequest;
import com.dinkycodes.DTO.TokenResponse;
import com.dinkycodes.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/auth/token")
public class AuthController {

    @Autowired
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/generate")
    public ResponseEntity<String> generate(@RequestBody TokenGenerationRequest tokenGenerationRequest) {
       return new ResponseEntity<>(authService.generateToken(tokenGenerationRequest), HttpStatus.OK);
    }

    @PostMapping("/validate")
    public ResponseEntity<TokenResponse> validate(@RequestBody TokenRequest token) {
        return new ResponseEntity<>( authService.validateToken(token),HttpStatus.OK);
    }
}
