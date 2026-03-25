package pl.jakub.galgan.todo.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pl.jakub.galgan.todo.dto.tasks.TaskCreateRequest;
import pl.jakub.galgan.todo.dto.tasks.TaskUpdateRequest;
import pl.jakub.galgan.todo.model.task.Task;
import pl.jakub.galgan.todo.model.task.TaskStatus;
import pl.jakub.galgan.todo.repository.TaskRepository;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public Task createTask(TaskCreateRequest taskCreateRequest) {
        Task newTask = new Task();
        newTask.setDescription(taskCreateRequest.description());
        newTask.setTitle(taskCreateRequest.title());
        newTask.setStatus(TaskStatus.NEW);
        return taskRepository.save(newTask);
    }

    public Page<Task> getTasks(TaskStatus status, Pageable pageable) {
        if (Objects.isNull(status)) {
            return taskRepository.findAll(pageable);
        }
        return taskRepository.findByStatus(status, pageable);
    }

    public Task getTaskById(Long taskId) {
        return taskRepository.findById(taskId).orElseThrow(() -> new EntityNotFoundException("Zadanie o ID: " + taskId + " nie zostało znalezione"));
    }

    public Task updateTask(Long taskId, TaskUpdateRequest taskUpdateRequest) {
        Task taskEntity = getTaskById(taskId);
        taskEntity.setTitle(taskUpdateRequest.title());
        taskEntity.setDescription(taskUpdateRequest.description());
        taskEntity.setStatus(taskUpdateRequest.status());
        return taskRepository.save(taskEntity);
    }

    public void deleteTask(Long taskId) {
        if (!taskRepository.existsById(taskId)) {
            throw new EntityNotFoundException("Zadanie o ID: " + taskId + " nie zostało znalezione");
        }
        taskRepository.deleteById(taskId);
    }

}
