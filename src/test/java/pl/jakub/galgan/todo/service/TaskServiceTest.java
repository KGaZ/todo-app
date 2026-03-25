package pl.jakub.galgan.todo.service;

import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.jakub.galgan.todo.model.task.Task;
import pl.jakub.galgan.todo.repository.TaskRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @Mock
    public TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    void testTaskFindWhenExists() {

        Long taskId = 1L;
        Task mockTask = new Task();
        mockTask.setId(taskId);
        mockTask.setTitle("Test Task Find");
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(mockTask));

        Task result = taskService.getTaskById(taskId);
        assertNotNull(result);
        assertEquals("Test Task Find", result.getTitle());

        verify(taskRepository, times(1)).findById(taskId);
    }

    @Test
    void testTaskFindWhenNotExists() {
        Long taskId = 2L;
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());
        assertThrows(
                EntityNotFoundException.class,
                () -> taskService.getTaskById(taskId)
        );
    }

}
