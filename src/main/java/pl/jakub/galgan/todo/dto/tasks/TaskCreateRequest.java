package pl.jakub.galgan.todo.dto.tasks;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskCreateRequest(
        @NotBlank(message = "Title can not be empty.")
        @Size(min = 1, max = 100)
        String title,
        @Size(max = 1000)
        String description
) {
}
