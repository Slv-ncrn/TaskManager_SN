package it;


public class MainTaskManager {
    
    private static void log(String msg) {
        IO.println(msg);
    }
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        Task t1 = new Task(1, "Primary task", 2);
        Task t2 = new Task(2, "Secondary task", 3);
        Task t3 = new Task(3, "Main Task",1);

        manager.addTask(t1);
        manager.addTask(t2);
        manager.addTask(t3);
        log(manager.toString());
        log(manager.getStats().stringTaskStats());
    }
}
