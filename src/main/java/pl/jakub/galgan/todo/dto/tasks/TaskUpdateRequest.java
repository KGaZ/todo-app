package pl.jakub.galgan.todo.dto.tasks;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import pl.jakub.galgan.todo.model.task.TaskStatus;

public record TaskUpdateRequest(
        @Size(min = 1, max = 100)
        @NotBlank(message = "Title can not be empty.")
        String title,
        @Size(max = 1000)
        String description,
        @NotNull(message = "Status is required.")
        TaskStatus status
) {
}
