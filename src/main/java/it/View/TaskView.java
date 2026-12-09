package it.View;

import java.util.List;
import it.Task;

public interface TaskView {
    void setObserver(TaskViewObserver observer);
    void start();
    void updateTaskList(List<Task> tasks);
    void showError(String msg);
    void showStatus(String status);
}