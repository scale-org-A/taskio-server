package com.taskio.server.repository;

import com.taskio.server.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
  List<Task> findByProjectId(Long projectId);

  List<Task> findByProjectIdAndAssignedToId(Long projectId, Long userId);
}
