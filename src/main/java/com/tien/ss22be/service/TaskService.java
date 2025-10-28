package com.tien.ss22be.service;


import com.tien.ss22be.dto.TaskRequestDTO;
import com.tien.ss22be.dto.TaskStatusUpdateDTO;
import com.tien.ss22be.entity.Task;

import java.util.List;

public interface TaskService {
    Task createTask(TaskRequestDTO dto);
    List<Task> getAllTasks();
    Task getTaskById(Long id);
    Task updateTask(Long id, TaskRequestDTO dto);
    Task updateStatus(Long id, TaskStatusUpdateDTO dto);
    void deleteTask(Long id);
}
