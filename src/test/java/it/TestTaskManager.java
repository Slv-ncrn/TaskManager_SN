package it;

import it.Enumeration.TaskStatus; 
import it.TaskExcep.InvalidPriorityException; 
import it.TaskExcep.TaskNotFoundException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach; 
import org.junit.jupiter.api.Test;

public class TestTaskManager {
    private TaskManager manager;

    @BeforeEach
    public void setUp() {
        manager = new TaskManager();
    }

    @Test
    public void testAddTaskAndGetId() throws TaskNotFoundException{
        Task t = new Task(1, "Test task", 3);
        assertTrue(manager.addTask(t));
        assertEquals(t, manager.getTaskById(1));
    }

    @Test
    public void testTaskNotFoundException() {
        assertThrows(TaskNotFoundException.class, () -> manager.getTaskById(99));
    }

    @Test
    public void testInvalidPriorityException() {
        assertThrows(InvalidPriorityException.class, () -> new Task(1, "Task Error", 10));
    }

    @Test
    public void testCompleteTask() throws TaskNotFoundException {
        Task t = new Task(2, "Task to do", 2);
        manager.addTask(t);

        manager.completeTask(2);

        assertEquals(
            TaskStatus.COMPLETED,
            manager.getTaskById(2).getStatus()
        );
    }

    @Test
    public void testPriorityQueueOrder() {
        Task tBassa = new Task(1, "Task Bassa Priorità", 5);
        Task tAlta = new Task(2, "Task Alta Priorità", 1);

        manager.addTask(tBassa);
        manager.addTask(tAlta);

        Task piuUrgente = manager.processNextTask();
        
        assertEquals(2, piuUrgente.getId());
    }
}
