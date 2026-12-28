package com.taskio.server.service.impl;

import com.taskio.server.dto.ProjectRequest;
import com.taskio.server.dto.ProjectResponse;
import com.taskio.server.dto.UserResponse;
import com.taskio.server.entity.Project;
import com.taskio.server.entity.User;
import com.taskio.server.repository.ProjectRepository;
import com.taskio.server.repository.TaskRepository;
import com.taskio.server.repository.UserRepository;
import com.taskio.server.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

  private final ProjectRepository projectRepository;
  private final UserRepository userRepository;
  private final TaskRepository taskRepository;

  @Override
  @Transactional
  @CacheEvict(value = { "projects", "myProjects" }, allEntries = true)
  public ProjectResponse createProject(ProjectRequest request, String ownerEmail) {
    User owner = userRepository.findByEmail(ownerEmail)
        .orElseThrow(() -> new RuntimeException("User not found"));

    Project project = Project.builder()
        .name(request.getName())
        .description(request.getDescription())
        .owner(owner)
        .build();

    Project savedProject = projectRepository.save(project);
    return mapToResponse(savedProject);
  }

  @Override
  @Transactional
  @CacheEvict(value = { "projects", "myProjects", "projectMembers" }, allEntries = true)
  public void deleteProject(Long projectId, String ownerEmail) {
    Project project = projectRepository.findById(projectId)
        .orElseThrow(() -> new RuntimeException("Project not found"));

    if (!project.getOwner().getEmail().equals(ownerEmail)) {
      throw new RuntimeException("Only owner can delete the project");
    }

    projectRepository.delete(project);
  }

  @Override
  @Transactional
  @CacheEvict(value = { "projects", "projectMembers" }, key = "#projectId")
  public ProjectResponse addMember(Long projectId, Long userId, String ownerEmail) {
    Project project = projectRepository.findById(projectId)
        .orElseThrow(() -> new RuntimeException("Project not found"));

    if (!project.getOwner().getEmail().equals(ownerEmail)) {
      throw new RuntimeException("Only owner can add members");
    }

    if (project.getMembers().size() >= 9) {
      throw new RuntimeException("Project can have at most 9 members excluding owner");
    }

    User userToAdd = userRepository.findById(userId)
        .orElseThrow(() -> new RuntimeException("User not found"));

    if (project.getOwner().getId().equals(userId)) {
      throw new RuntimeException("Owner is already in the project");
    }

    if (project.getMembers().contains(userToAdd)) {
      throw new RuntimeException("User is already a member");
    }

    project.getMembers().add(userToAdd);
    return mapToResponse(projectRepository.save(project));
  }

  @Override
  @Cacheable(value = "myProjects", key = "#email")
  public List<ProjectResponse> getMyProjects(String email) {
    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    List<Project> owned = projectRepository.findByOwner(user);
    List<Project> joined = user.getJoinedProjects();

    owned.addAll(joined);
    return owned.stream().distinct().map(this::mapToResponse).collect(Collectors.toList());
  }

  @Override
  @Cacheable(value = "projects", key = "#projectId")
  public ProjectResponse getProject(Long projectId) {
    Project project = projectRepository.findById(projectId)
        .orElseThrow(() -> new RuntimeException("Project not found"));
    return mapToResponse(project);
  }

  private ProjectResponse mapToResponse(Project project) {
    return ProjectResponse.builder()
        .id(project.getId())
        .name(project.getName())
        .description(project.getDescription())
        .ownerId(project.getOwner().getId())
        .memberIds(project.getMembers().stream().map(User::getId).collect(Collectors.toList()))
        .build();
  }

  @Override
  @Cacheable(value = "projectMembers", key = "#projectId")
  public List<UserResponse> getProjectMembers(Long projectId) {
    Project project = projectRepository.findById(projectId)
        .orElseThrow(() -> new RuntimeException("Project not found"));

    List<UserResponse> members = new java.util.ArrayList<>();

    // Add owner
    members.add(mapToUserResponse(project.getOwner()));

    // Add other members
    members.addAll(project.getMembers().stream()
        .map(this::mapToUserResponse)
        .collect(Collectors.toList()));

    return members;
  }

  private UserResponse mapToUserResponse(User user) {
    return UserResponse.builder()
        .id(user.getId())
        .username(user.getUsername())
        .email(user.getEmail())
        .build();
  }

  @Override
  @Transactional
  @CacheEvict(value = { "projects", "projectMembers" }, key = "#projectId")
  public ProjectResponse removeMember(Long projectId, Long userId, String ownerEmail) {
    Project project = projectRepository.findById(projectId)
        .orElseThrow(() -> new RuntimeException("Project not found"));

    if (!project.getOwner().getEmail().equals(ownerEmail)) {
      throw new RuntimeException("Only owner can remove members");
    }

    User userToRemove = userRepository.findById(userId)
        .orElseThrow(() -> new RuntimeException("User not found"));

    if (!project.getMembers().contains(userToRemove)) {
      throw new RuntimeException("User is not a member of this project");
    }

    // Unassign all tasks assigned to this user in this project
    var tasks = taskRepository.findByProjectIdAndAssignedToId(projectId, userId);
    tasks.forEach(task -> task.setAssignedTo(null));
    taskRepository.saveAll(tasks);

    // Remove user from project members
    project.getMembers().remove(userToRemove);
    return mapToResponse(projectRepository.save(project));
  }
}
