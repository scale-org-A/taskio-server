package com.taskio.server.service;

import com.taskio.server.dto.AuthResponse;
import com.taskio.server.dto.LoginRequest;
import com.taskio.server.dto.SignupRequest;
import com.taskio.server.dto.UserResponse;

import java.util.List;

public interface UserService {
  AuthResponse registerUser(SignupRequest signupRequest);

  AuthResponse loginUser(LoginRequest loginRequest);

  AuthResponse getCurrentUser(String email);

  List<UserResponse> searchUsersByEmail(String email);
}
