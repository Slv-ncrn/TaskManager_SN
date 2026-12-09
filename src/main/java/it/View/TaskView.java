package it.View;

public interface TaskView {
    void setObserver(TaskViewObserver observer);
    void start();
    void updateTaskList();
    void showError();
    void showStatus();
}