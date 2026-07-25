package com.aayaniqbal.authservice.controller;

import com.aayaniqbal.authservice.dto.LoginRequestDTO;
import com.aayaniqbal.authservice.dto.LoginResponseDTO;
import com.aayaniqbal.authservice.response.ApiResponse;
import com.aayaniqbal.authservice.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RequiredArgsConstructor
@RestController
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Generate token on user login")
    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginRequestDTO loginRequestDTO) {

        Optional<String> tokenOptional = authService.authenticate(loginRequestDTO);

        if(tokenOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse("Invalid Login Credentials", null));
        }

        String token = tokenOptional.get();
        return ResponseEntity.ok().body(new ApiResponse("Success!", new LoginResponseDTO(token)));

    }

    @Operation(summary = "Validate Token")
    @GetMapping("/validate")
    public ResponseEntity<ApiResponse> validateToken(@RequestHeader("Authorization") String authHeader) {

        // Authorization: Bearer <token>

        if(authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse("Invalid Token", null));
        }

        return authService.validateToken(authHeader.substring(7))
                ? ResponseEntity.ok().body(new ApiResponse("Valid", null))
                : ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse("Invalid Token", null));
    }


}
