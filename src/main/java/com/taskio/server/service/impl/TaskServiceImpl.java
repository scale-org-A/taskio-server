package com.taskio.server.service.impl;

import com.taskio.server.dto.TaskRequest;
import com.taskio.server.dto.TaskResponse;
import com.taskio.server.entity.Project;
import com.taskio.server.entity.Task;
import com.taskio.server.entity.TaskStatus;
import com.taskio.server.entity.User;
import com.taskio.server.repository.ProjectRepository;
import com.taskio.server.repository.TaskRepository;
import com.taskio.server.repository.UserRepository;
import com.taskio.server.service.TaskService;
import com.taskio.server.service.TaskStatusService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

  private final TaskRepository taskRepository;
  private final ProjectRepository projectRepository;
  private final UserRepository userRepository;
  private final TaskStatusService taskStatusService;

  @Override
  @Transactional
  @CacheEvict(value = "projectTasks", key = "#request.projectId")
  public TaskResponse createTask(TaskRequest request, String creatorEmail) {
    User creator = userRepository.findByEmail(creatorEmail)
        .orElseThrow(() -> new RuntimeException("User not found"));

    Project project = projectRepository.findById(request.getProjectId())
        .orElseThrow(() -> new RuntimeException("Project not found"));

    TaskStatus status = taskStatusService.getByName(request.getStatus());

    Task task = Task.builder()
        .title(request.getTitle())
        .description(request.getDescription())
        .project(project)
        .status(status)
        .createdBy(creator)
        .build();

    if (request.getAssignedToId() != null) {
      User assignedTo = userRepository.findById(request.getAssignedToId())
          .orElseThrow(() -> new RuntimeException("Assigned user not found"));
      task.setAssignedTo(assignedTo);
    }

    return mapToResponse(taskRepository.save(task));
  }

  @Override
  @Transactional
  @CacheEvict(value = "projectTasks", allEntries = true)
  public TaskResponse updateTask(Long taskId, TaskRequest request) {
    Task task = taskRepository.findById(taskId)
        .orElseThrow(() -> new RuntimeException("Task not found"));

    task.setTitle(request.getTitle());
    task.setDescription(request.getDescription());
    task.setStatus(taskStatusService.getByName(request.getStatus()));

    if (request.getAssignedToId() != null) {
      User assignedTo = userRepository.findById(request.getAssignedToId())
          .orElseThrow(() -> new RuntimeException("Assigned user not found"));
      task.setAssignedTo(assignedTo);
    } else {
      task.setAssignedTo(null);
    }

    return mapToResponse(taskRepository.save(task));
  }

  @Override
  @Transactional
  @CacheEvict(value = "projectTasks", allEntries = true)
  public void deleteTask(Long taskId) {
    taskRepository.deleteById(taskId);
  }

  @Override
  @Cacheable(value = "projectTasks", key = "#projectId")
  public List<TaskResponse> getTasksByProject(Long projectId) {
    return taskRepository.findByProjectId(projectId).stream()
        .map(this::mapToResponse)
        .collect(Collectors.toList());
  }

  @Override
  @Transactional
  @CacheEvict(value = "projectTasks", allEntries = true)
  public TaskResponse assignTask(Long taskId, Long userId) {
    Task task = taskRepository.findById(taskId)
        .orElseThrow(() -> new RuntimeException("Task not found"));

    User user = userRepository.findById(userId)
        .orElseThrow(() -> new RuntimeException("User not found"));

    task.setAssignedTo(user);
    return mapToResponse(taskRepository.save(task));
  }

  private TaskResponse mapToResponse(Task task) {
    return TaskResponse.builder()
        .id(task.getId())
        .title(task.getTitle())
        .description(task.getDescription())
        .status(task.getStatus().getName())
        .assignedToId(task.getAssignedTo() != null ? task.getAssignedTo().getId() : null)
        .createdById(task.getCreatedBy().getId())
        .projectId(task.getProject().getId())
        .build();
  }
}
