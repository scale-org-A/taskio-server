package com.taskio.server.service.impl;

import com.taskio.server.dto.AuthResponse;
import com.taskio.server.dto.LoginRequest;
import com.taskio.server.dto.SignupRequest;
import com.taskio.server.dto.UserResponse;
import com.taskio.server.entity.User;
import com.taskio.server.repository.UserRepository;
import com.taskio.server.security.JwtUtils;
import com.taskio.server.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authenticationManager;
  private final JwtUtils jwtUtils;

  @Override
  public AuthResponse registerUser(SignupRequest signupRequest) {
    if (userRepository.existsByUsername(signupRequest.getUsername())) {
      throw new RuntimeException("Error: Username is already taken!");
    }

    if (userRepository.existsByEmail(signupRequest.getEmail())) {
      throw new RuntimeException("Error: Email is already in use!");
    }

    User user = User.builder()
        .username(signupRequest.getUsername())
        .email(signupRequest.getEmail())
        .password(passwordEncoder.encode(signupRequest.getPassword()))
        .build();

    userRepository.save(user);

    return AuthResponse.builder()
        .message("User registered successfully!")
        .username(user.getUsername())
        .email(user.getEmail())
        .userId(user.getId())
        .build();
  }

  @Override
  public AuthResponse loginUser(LoginRequest loginRequest) {
    Authentication authentication = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

    SecurityContextHolder.getContext().setAuthentication(authentication);
    String jwt = jwtUtils.generateToken(authentication.getName());

    User user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow();

    return AuthResponse.builder()
        .message("Login successful!")
        .accessToken(jwt)
        .username(user.getUsername())
        .email(user.getEmail())
        .userId(user.getId())
        .build();
  }

  @Override
  public AuthResponse getCurrentUser(String email) {
    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    return AuthResponse.builder()
        .message("User details retrieved successfully")
        .username(user.getUsername())
        .email(user.getEmail())
        .userId(user.getId())
        .build();
  }

  @Override
  public List<UserResponse> searchUsersByEmail(String email) {
    return userRepository.findByEmailContainingIgnoreCase(email).stream()
        .map(user -> UserResponse.builder()
            .id(user.getId())
            .username(user.getUsername())
            .email(user.getEmail())
            .build())
        .collect(Collectors.toList());
  }
}
