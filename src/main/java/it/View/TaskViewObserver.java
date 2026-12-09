package it.View;

public interface TaskViewObserver {
    void addTask(String title, int priority);
    void completeTask(int id);
}
