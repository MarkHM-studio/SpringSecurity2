package com.idat.security2.controller;

import com.idat.security2.dto.LoginRequest;
import com.idat.security2.dto.LoginResponse;
import com.idat.security2.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest loginRequest
            ){
        try {
            LoginResponse response = authService.login(loginRequest);
            return ResponseEntity.ok(response);
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().build();
        }
    }
}
