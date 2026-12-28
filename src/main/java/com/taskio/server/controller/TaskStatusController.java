package com.taskio.server.controller;

import com.taskio.server.dto.TaskStatusResponse;
import com.taskio.server.service.TaskStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/task-statuses")
@RequiredArgsConstructor
public class TaskStatusController {

  private final TaskStatusService taskStatusService;

  @GetMapping
  public ResponseEntity<List<TaskStatusResponse>> getAllStatuses() {
    return ResponseEntity.ok(taskStatusService.getAllStatuses());
  }
}
