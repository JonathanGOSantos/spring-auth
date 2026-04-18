package dev.jonathan.spring_auth.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.jonathan.spring_auth.dto.request.LoginRequest;
import dev.jonathan.spring_auth.dto.request.RegisterRequest;
import dev.jonathan.spring_auth.service.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  @PostMapping("/register")
  public ResponseEntity<Void> register(@Valid @RequestBody RegisterRequest request) {
    authService.register(request);
    return ResponseEntity.status(HttpStatus.CREATED).build();
  }

  @PostMapping("/login")
  public ResponseEntity<Void> login(@Valid @RequestBody LoginRequest request) {
    HttpHeaders headers = authService.login(request);
    
    return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
}

  @PostMapping("/refresh")
  public ResponseEntity<Void> refresh(@CookieValue(value = "refresh_token", defaultValue = "") String refreshToken, HttpServletResponse response) {
    HttpHeaders headers = authService.refresh(refreshToken);
      
    return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
  }

  @PostMapping("/logout")
  public ResponseEntity<Void> logout(@CookieValue(value = "refresh_token", defaultValue = "") String refreshToken, HttpServletResponse response) {
    HttpHeaders headers = authService.logout(refreshToken);
      
    return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
  }
}
