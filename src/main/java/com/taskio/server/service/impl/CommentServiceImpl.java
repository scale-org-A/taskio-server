package com.taskio.server.service.impl;

import com.taskio.server.dto.CommentRequest;
import com.taskio.server.dto.CommentResponse;
import com.taskio.server.entity.Comment;
import com.taskio.server.entity.Task;
import com.taskio.server.entity.User;
import com.taskio.server.repository.CommentRepository;
import com.taskio.server.repository.TaskRepository;
import com.taskio.server.repository.UserRepository;
import com.taskio.server.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

  private final CommentRepository commentRepository;
  private final TaskRepository taskRepository;
  private final UserRepository userRepository;

  @Override
  @Transactional
  @CacheEvict(value = "comments", key = "#taskId")
  public CommentResponse addComment(Long taskId, CommentRequest request, String email) {
    Task task = taskRepository.findById(taskId)
        .orElseThrow(() -> new RuntimeException("Task not found"));

    User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));

    Comment comment = Comment.builder()
        .text(request.getText())
        .task(task)
        .user(user)
        .build();

    return mapToResponse(commentRepository.save(comment));
  }

  @Override
  @Cacheable(value = "comments", key = "#taskId")
  public List<CommentResponse> getCommentsByTask(Long taskId) {
    return commentRepository.findByTaskIdOrderByCreatedAtDesc(taskId).stream()
        .map(this::mapToResponse)
        .collect(Collectors.toList());
  }

  private CommentResponse mapToResponse(Comment comment) {
    return CommentResponse.builder()
        .id(comment.getId())
        .text(comment.getText())
        .username(comment.getUser().getUsername())
        .taskId(comment.getTask().getId())
        .createdAt(comment.getCreatedAt())
        .build();
  }
}
