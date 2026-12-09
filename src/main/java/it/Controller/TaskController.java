package it.Controller;

import it.Task;
import it.TaskManager;
import it.ImplView.SwingTaskView;
import it.TaskExcep.InvalidPriorityException;
import it.TaskExcep.TaskNotFoundException;
import it.View.TaskViewObserver;

public class TaskController implements TaskViewObserver{
    
    private SwingTaskView view;
    private TaskManager model;
    private int countTask = 0;

    public TaskController() {
        this.view = new SwingTaskView();
        this.model = new TaskManager();
        this.view.setObserver(this);
        this.view.start();
        this.view.showStatus("Pronto - Newssin task");
    }

    @Override 
    public void addTask(String title, int priority) {
        try {
            Task newTask = new Task(countTask, title, priority);
            this.model.addTask(newTask);
            this.view.updateTaskList(this.model.getSortedTasks());
            countTask++;
            this.view.showStatus("Task " + title + " added succesfuly!");
        } catch (InvalidPriorityException e) {
            this.view.showError(e.getMessage());
        }
        
    }

    @Override
    public void completeTask(int id) {
        try {
            this.model.completeTask(id);
            this.view.updateTaskList(this.model.getSortedTasks());
            this.view.showStatus("Task " + id + " completed succesfuly!");
        } catch (TaskNotFoundException e) {
            this.view.showError(e.getMessage());
        }
    }

    public static void main(String[] args) {
        new TaskController();
    }
}
