package test;

import main.exception.DuplicateTaskIdException;
import main.exception.TaskNotFoundException;
import main.model.Task;
import main.model.TaskPriority;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import main.repository.TaskRepository;
import main.service.TaskService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        TaskRepository repository = new TaskRepository();
        taskService = new TaskService(repository);
    }

    @Test
    void testCreateValidTaskSucceeds() {
        Task task = taskService.createTask(1L, "Write Unit Tests", TaskPriority.HIGH);
        assertNotNull(task);
        assertEquals(1L, task.getId());
        assertEquals("Write Unit Tests", task.getTitle());
    }

    @Test
    void testCreateTaskWithEmptyTitleFails() {
        assertThrows (IllegalArgumentException.class, () -> {
            taskService.createTask(1L, "   ", TaskPriority.LOW);
        });
    }

    @Test
    void testPreventDuplicateTaskId() {
        taskService.createTask(1L, "First Task", TaskPriority.LOW);
        assertThrows(DuplicateTaskIdException.class, () -> {
            taskService.createTask(1L, "Duplicate Task", TaskPriority.HIGH);
        });
    }


    @Test
    void testFilterTasksByPriority() {
        taskService.createTask(1L, "Task One", TaskPriority.HIGH);
        taskService.createTask(2L, "Task Two", TaskPriority.LOW);
        taskService.createTask(3L, "Task Three", TaskPriority.HIGH);

        List<Task> highPriorityTasks = taskService.filterByPriority(TaskPriority.HIGH);
        assertEquals(2, highPriorityTasks.size());
    }


}
