package com.taskio.server.controller;

import com.taskio.server.dto.CommentRequest;
import com.taskio.server.dto.CommentResponse;
import com.taskio.server.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks/{taskId}/comments")
@RequiredArgsConstructor
public class CommentController {

  private final CommentService commentService;

  @PostMapping
  public ResponseEntity<CommentResponse> addComment(
      @PathVariable Long taskId,
      @RequestBody CommentRequest request,
      Authentication authentication) {
    return ResponseEntity.ok(commentService.addComment(taskId, request, authentication.getName()));
  }

  @GetMapping
  public ResponseEntity<List<CommentResponse>> getCommentsByTask(@PathVariable Long taskId) {
    return ResponseEntity.ok(commentService.getCommentsByTask(taskId));
  }
}
