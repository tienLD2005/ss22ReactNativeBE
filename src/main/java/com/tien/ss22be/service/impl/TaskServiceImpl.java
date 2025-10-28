package com.tien.ss22be.service.impl;

import com.tien.ss22be.dto.*;
import com.tien.ss22be.entity.Status;
import com.tien.ss22be.entity.Task;
import com.tien.ss22be.exception.ResourceNotFoundException;
import com.tien.ss22be.repository.TaskRepository;
import com.tien.ss22be.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public Task createTask(TaskRequestDTO dto) {
        Task task = Task.builder()
                .name(dto.getName())
                .priority(dto.getPriority())
                .description(dto.getDescription())
                .status(Status.PENDING)
                .build();
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Khong tim that id"+id));
    }

    @Override
    public Task updateTask(Long id, TaskRequestDTO dto) {
        Task task = getTaskById(id);
        task.setName(dto.getName());
        task.setPriority(dto.getPriority());
        task.setDescription(dto.getDescription());
        return taskRepository.save(task);
    }

    @Override
    public Task updateStatus(Long id, TaskStatusUpdateDTO dto) {
        Task task = getTaskById(id);
        task.setStatus(dto.getStatus());
        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }
}
