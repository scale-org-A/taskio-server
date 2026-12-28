package com.taskio.server.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SignupRequest {
  private String username;
  private String email;
  private String password;
}
