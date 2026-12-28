package com.taskio.server.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponse implements Serializable {
  private static final long serialVersionUID = 1L;
  private Long id;
  private String title;
  private String description;
  private String status;
  private Long assignedToId;
  private Long createdById;
  private Long projectId;
}
