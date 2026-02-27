package com.yasaruniversity.mcpserverproject.repository;

import com.yasaruniversity.mcpserverproject.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}
