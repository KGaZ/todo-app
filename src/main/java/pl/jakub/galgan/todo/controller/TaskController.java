package pl.jakub.galgan.todo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.jakub.galgan.todo.dto.tasks.TaskCreateRequest;
import pl.jakub.galgan.todo.dto.tasks.TaskUpdateRequest;
import pl.jakub.galgan.todo.model.task.Task;
import pl.jakub.galgan.todo.model.task.TaskStatus;
import pl.jakub.galgan.todo.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Tag(name = "Tasks", description = "Endpoints to manage tasks (TODO)")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @Operation(summary = "Add new task")
    public ResponseEntity<Task> addTask(@Valid @RequestBody TaskCreateRequest taskCreateRequest) {
        Task createdTask = taskService.createTask(taskCreateRequest);
        return new ResponseEntity<>(createdTask, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get task page")
    public ResponseEntity<Page<Task>> getTasksPage(
            @RequestParam(required = false) TaskStatus status,
            @ParameterObject Pageable pageable) {
        Page<Task> tasks = taskService.getTasks(status, pageable);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get task by ID")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        Task task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update existing task")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskUpdateRequest taskUpdateRequest) {
        Task updatedTask = taskService.updateTask(id, taskUpdateRequest);
        return ResponseEntity.ok(updatedTask);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete task")
    public ResponseEntity<Void> deleteTaskById(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

}
