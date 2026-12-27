package com.luty.todolist.domain.repository;

import com.luty.todolist.domain.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface TaskRepository extends JpaRepository<Task, BigDecimal> {
}
