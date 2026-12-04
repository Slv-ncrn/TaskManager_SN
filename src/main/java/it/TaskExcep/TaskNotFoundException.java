package it.TaskExcep;

public class TaskNotFoundException extends Exception{
    public TaskNotFoundException(int id) {
        super("Task not found on " + id + " ID.");
    }
}
