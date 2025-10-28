package com.tien.ss22be.dto;
import com.tien.ss22be.entity.Priority;
import com.tien.ss22be.entity.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TaskRequestDTO {
    @NotBlank
    private String name;

    @NotNull
    private Priority priority;

    private String description;
}
