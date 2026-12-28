package com.taskio.server.service;

import com.taskio.server.dto.TaskRequest;
import com.taskio.server.dto.TaskResponse;

import java.util.List;

public interface TaskService {
  TaskResponse createTask(TaskRequest request, String creatorEmail);

  TaskResponse updateTask(Long taskId, TaskRequest request);

  void deleteTask(Long taskId);

  List<TaskResponse> getTasksByProject(Long projectId);

  TaskResponse assignTask(Long taskId, Long userId);
}
