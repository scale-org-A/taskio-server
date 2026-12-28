package com.taskio.server.repository;

import com.taskio.server.entity.Project;
import com.taskio.server.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
  List<Project> findByOwner(User owner);
}
