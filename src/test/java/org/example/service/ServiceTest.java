package org.example.service;

import org.example.Entity.Status;
import org.example.Entity.TODO;
import org.example.Repository.Repository;
import org.example.Service.Service;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith (MockitoExtension.class)
class ServiceTest {
    private Repository repository;
    private Service service;

    @BeforeEach
    void setUp() {
        // Создаем мок репозитория
        repository = mock(Repository.class);
        // Передаем мок в сервис
        service = new Service(repository);
    }

    @Test
    void testAddTask_ShouldCreateAndSaveTask() {
        String name = "Test Task";
        String description = "Description";
        LocalDate dueDate = LocalDate.of(2024, 8, 15);
        Integer initialIdCounter = service.getIdCounterTask();

        // Act
        service.addTask(name, description, dueDate);

        // Assert
        verify(repository).createTask(any(TODO.class));
        // Проверяем, что ID увеличился на 1
        assertEquals(initialIdCounter + 1, service.getIdCounterTask());
    }

    @Test
    void testEditStatus_ShouldUpdateStatus() {
        // Arrange
        Integer taskId = 1;
        TODO task = new TODO(taskId, "Name", "Desc", Status.TODO, LocalDate.now());

        when(repository.getTask(taskId)).thenReturn(task);

        // Act
        service.editStatus(taskId, Status.DONE);

        // Assert
        assertEquals(Status.DONE, task.getStatus());
        verify(repository).updateTask(task);
    }

    @Test
    void testEditStatus_TaskNotFound_ShouldThrowNullPointerException() {
        Integer taskId = 999;

        when(repository.getTask(taskId)).thenReturn(null);

        assertThrows(NullPointerException.class, () -> {
            service.editStatus(taskId, Status.DONE);
        });
    }

    @Test
    void testEditDueDate_ShouldUpdateDueDate() {
        // Arrange
        Integer taskId = 2;
        LocalDate newDueDate = LocalDate.of(2024, 12, 31);
        TODO task = new TODO(taskId, "Name", "Desc", Status.TODO, LocalDate.of(2024, 1, 1));

        when(repository.getTask(taskId)).thenReturn(task);

        // Act
        service.editDueDate(taskId, newDueDate);

        // Assert
        assertEquals(newDueDate, task.getDueDate());
        verify(repository).updateTask(task);
    }

    @Test
    void testEditDueDate_TaskNotFound_ShouldThrowNullPointerException() {
        Integer taskId = 999;

        when(repository.getTask(taskId)).thenReturn(null);

        assertThrows(NullPointerException.class, () -> {
            service.editDueDate(taskId, LocalDate.of(2025,1,1));
        });
    }
}
