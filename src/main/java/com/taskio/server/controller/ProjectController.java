package com.taskio.server.controller;

import com.taskio.server.dto.ProjectRequest;
import com.taskio.server.dto.ProjectResponse;
import com.taskio.server.dto.UserResponse;
import com.taskio.server.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

  private final ProjectService projectService;

  @PostMapping
  public ResponseEntity<ProjectResponse> createProject(@RequestBody ProjectRequest request,
      Authentication authentication) {
    return ResponseEntity.ok(projectService.createProject(request, authentication.getName()));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteProject(@PathVariable Long id, Authentication authentication) {
    projectService.deleteProject(id, authentication.getName());
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/{id}/members/{userId}")
  public ResponseEntity<ProjectResponse> addMember(@PathVariable Long id, @PathVariable Long userId,
      Authentication authentication) {
    return ResponseEntity.ok(projectService.addMember(id, userId, authentication.getName()));
  }

  @GetMapping("/my-projects")
  public ResponseEntity<List<ProjectResponse>> getMyProjects(Authentication authentication) {
    return ResponseEntity.ok(projectService.getMyProjects(authentication.getName()));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ProjectResponse> getProject(@PathVariable Long id) {
    return ResponseEntity.ok(projectService.getProject(id));
  }

  @GetMapping("/{id}/members")
  public ResponseEntity<List<UserResponse>> getProjectMembers(@PathVariable Long id) {
    return ResponseEntity.ok(projectService.getProjectMembers(id));
  }

  @DeleteMapping("/{id}/members/{userId}")
  public ResponseEntity<ProjectResponse> removeMember(@PathVariable Long id, @PathVariable Long userId,
      Authentication authentication) {
    return ResponseEntity.ok(projectService.removeMember(id, userId, authentication.getName()));
  }
}
