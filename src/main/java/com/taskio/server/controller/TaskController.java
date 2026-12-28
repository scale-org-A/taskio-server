package com.taskio.server.controller;

import com.taskio.server.dto.TaskRequest;
import com.taskio.server.dto.TaskResponse;
import com.taskio.server.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

  private final TaskService taskService;

  @PostMapping
  public ResponseEntity<TaskResponse> createTask(@RequestBody TaskRequest request, Authentication authentication) {
    return ResponseEntity.ok(taskService.createTask(request, authentication.getName()));
  }

  @PutMapping("/{id}")
  public ResponseEntity<TaskResponse> updateTask(@PathVariable Long id, @RequestBody TaskRequest request) {
    return ResponseEntity.ok(taskService.updateTask(id, request));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
    taskService.deleteTask(id);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/project/{projectId}")
  public ResponseEntity<List<TaskResponse>> getTasksByProject(@PathVariable Long projectId) {
    return ResponseEntity.ok(taskService.getTasksByProject(projectId));
  }

  @PatchMapping("/{id}/assign/{userId}")
  public ResponseEntity<TaskResponse> assignTask(@PathVariable Long id, @PathVariable Long userId) {
    return ResponseEntity.ok(taskService.assignTask(id, userId));
  }
}
