package com.taskio.server.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommentResponse implements Serializable {
  private static final long serialVersionUID = 1L;
  private Long id;
  private String text;
  private String username;
  private Long taskId;
  private LocalDateTime createdAt;
}
