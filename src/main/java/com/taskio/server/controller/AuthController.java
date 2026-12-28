package com.taskio.server.controller;

import com.taskio.server.dto.AuthResponse;
import com.taskio.server.dto.LoginRequest;
import com.taskio.server.dto.SignupRequest;
import com.taskio.server.service.impl.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

  private final UserServiceImpl userService;

  @PostMapping("/signup")
  public ResponseEntity<AuthResponse> signup(@RequestBody SignupRequest signupRequest) {
    try {
      AuthResponse response = userService.registerUser(signupRequest);
      return new ResponseEntity<>(response, HttpStatus.CREATED);
    } catch (RuntimeException e) {
      return new ResponseEntity<>(AuthResponse.builder().message(e.getMessage()).build(), HttpStatus.BAD_REQUEST);
    }
  }

  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest) {
    try {
      AuthResponse response = userService.loginUser(loginRequest);
      return new ResponseEntity<>(response, HttpStatus.OK);
    } catch (RuntimeException e) {
      return new ResponseEntity<>(AuthResponse.builder().message(e.getMessage()).build(), HttpStatus.UNAUTHORIZED);
    }
  }

  @GetMapping("/me")
  public ResponseEntity<AuthResponse> getCurrentUser(org.springframework.security.core.Authentication authentication) {
    try {
      AuthResponse response = userService.getCurrentUser(authentication.getName());
      return new ResponseEntity<>(response, HttpStatus.OK);
    } catch (RuntimeException e) {
      return new ResponseEntity<>(AuthResponse.builder().message(e.getMessage()).build(), HttpStatus.UNAUTHORIZED);
    }
  }
}
