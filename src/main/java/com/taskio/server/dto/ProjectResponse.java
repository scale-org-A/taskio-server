package com.taskio.server.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectResponse implements Serializable {
  private static final long serialVersionUID = 1L;
  private Long id;
  private String name;
  private String description;
  private Long ownerId;
  private List<Long> memberIds;
}
