package com.taskio.server.controller;

import com.taskio.server.dto.UserResponse;
import com.taskio.server.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

  private final UserService userService;

  @GetMapping("/search")
  public ResponseEntity<List<UserResponse>> searchUsers(@RequestParam String email) {
    return ResponseEntity.ok(userService.searchUsersByEmail(email));
  }
}
