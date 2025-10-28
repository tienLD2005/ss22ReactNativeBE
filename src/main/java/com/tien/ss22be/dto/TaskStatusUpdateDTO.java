package com.tien.ss22be.dto;

import com.tien.ss22be.entity.Status;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TaskStatusUpdateDTO {
    @NotNull
    private Status status;
}
