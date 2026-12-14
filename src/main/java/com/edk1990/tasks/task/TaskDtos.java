package com.edk1990.tasks.task;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public final class TaskDtos {

    private TaskDtos() {
    }

    public record TaskRequest(
            @NotBlank(message = "o título é obrigatório")
            @Size(max = 120, message = "o título deve ter no máximo 120 caracteres")
            String title,

            @Size(max = 1000, message = "a descrição deve ter no máximo 1000 caracteres")
            String description,

            TaskStatus status
    ) {
    }

    public record TaskResponse(
            Long id,
            String title,
            String description,
            TaskStatus status,
            Instant createdAt,
            Instant updatedAt
    ) {
        static TaskResponse from(Task task) {
            return new TaskResponse(
                    task.getId(),
                    task.getTitle(),
                    task.getDescription(),
                    task.getStatus(),
                    task.getCreatedAt(),
                    task.getUpdatedAt());
        }
    }
}
