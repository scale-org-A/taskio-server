package com.taskio.server.service;

import com.taskio.server.dto.CommentRequest;
import com.taskio.server.dto.CommentResponse;

import java.util.List;

public interface CommentService {
  CommentResponse addComment(Long taskId, CommentRequest request, String email);

  List<CommentResponse> getCommentsByTask(Long taskId);
}
