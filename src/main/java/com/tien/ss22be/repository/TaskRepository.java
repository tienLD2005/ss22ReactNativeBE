package com.tien.ss22be.repository;

import com.tien.ss22be.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
