package com.taskio.server.service;

import com.taskio.server.dto.TaskStatusResponse;
import com.taskio.server.entity.TaskStatus;

import java.util.List;

public interface TaskStatusService {
  List<TaskStatusResponse> getAllStatuses();

  TaskStatus getByName(String name);

  void seedStatuses();
}
