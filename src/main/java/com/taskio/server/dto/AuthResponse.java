package com.taskio.server.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {
  private String accessToken;
  private String message;
  private String username;
  private String email;
  private Long userId;
}
