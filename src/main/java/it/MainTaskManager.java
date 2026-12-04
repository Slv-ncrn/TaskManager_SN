package it;

import it.TaskExcep.TaskNotFoundException;

public class MainTaskManager {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        Task t1 = new Task(1, "Primary task", 2);
        Task t2 = new Task(2, "Secondary task", 3);
        Task t3 = new Task(3, "Main Task", 1);

        manager.addTask(t1);
        manager.addTask(t2);
        manager.addTask(t3);

        log("--- STATO INIZIALE ---");
        log(manager.getStats().stringTaskStats());

        // Completamento di un task valido
        try {
            manager.completeTask(2);
            log("\nTask ID 2 completato con successo!");
        } catch (TaskNotFoundException e) {
            log("[ERRORE]: " + e.getMessage());
        }

        log("\n--- STATO AGGIORNATO ---");
        log(manager.getStats().stringTaskStats());
    }
    private static void log(String msg) {
        IO.println(msg);
    }
}
