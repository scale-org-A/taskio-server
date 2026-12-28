package com.taskio.server.service;

import com.taskio.server.dto.ProjectRequest;
import com.taskio.server.dto.ProjectResponse;
import com.taskio.server.dto.UserResponse;

import java.util.List;

public interface ProjectService {
  ProjectResponse createProject(ProjectRequest request, String ownerEmail);

  void deleteProject(Long projectId, String ownerEmail);

  ProjectResponse addMember(Long projectId, Long userId, String ownerEmail);

  List<ProjectResponse> getMyProjects(String email);

  ProjectResponse getProject(Long projectId);

  List<UserResponse> getProjectMembers(Long projectId);

  ProjectResponse removeMember(Long projectId, Long userId, String ownerEmail);
}
