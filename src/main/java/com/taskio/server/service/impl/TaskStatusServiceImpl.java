package com.taskio.server.service.impl;

import com.taskio.server.dto.TaskStatusResponse;
import com.taskio.server.entity.TaskStatus;
import com.taskio.server.repository.TaskStatusRepository;
import com.taskio.server.service.TaskStatusService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskStatusServiceImpl implements TaskStatusService {

  private final TaskStatusRepository taskStatusRepository;

  @Override
  public List<TaskStatusResponse> getAllStatuses() {
    return taskStatusRepository.findAll().stream()
        .map(status -> TaskStatusResponse.builder()
            .id(status.getId())
            .name(status.getName())
            .build())
        .collect(Collectors.toList());
  }

  @Override
  public TaskStatus getByName(String name) {
    return taskStatusRepository.findByName(name)
        .orElseThrow(() -> new RuntimeException("Status not found: " + name));
  }

  @Override
  @PostConstruct
  public void seedStatuses() {
    List<String> statuses = Arrays.asList(
        "backlog", "analise", "to-do", "development",
        "development-done", "test", "wait-for-deploy");

    for (String statusName : statuses) {
      if (taskStatusRepository.findByName(statusName).isEmpty()) {
        taskStatusRepository.save(TaskStatus.builder().name(statusName).build());
      }
    }
  }
}
