
package it;

import it.ImplView.SwingTaskView;
import it.TaskExcep.InvalidPriorityException;
import it.TaskExcep.TaskNotFoundException;

public class MainTaskManager {

    private final SwingTaskView mainFrame;

    public MainTaskManager() {
        this.mainFrame = new SwingTaskView();
        this.mainFrame.start();
    }
    private static void log(String msg) {
        System.out.println(msg);
    }

    public static void main(String[] args) {
        log("=== TASKFLOW MANAGER - DEMO CONSOLE ===\n");
        TaskManager manager = new TaskManager();

        // 1. Creazione e aggiunta Task
        try {
            Task t1 = new Task(1, "Fix Critico DB", 1);
            Task t2 = new Task(2, "Scrittura Documentazione", 4);
            Task t3 = new Task(3, "Refactoring Modulo Core", 2);

            manager.addTask(t1);
            manager.addTask(t2);
            manager.addTask(t3);
            log("Task aggiunti con successo!");
        } catch (InvalidPriorityException e) {
            log("[ERRORE CREAZIONE]: " + e.getMessage());
        }

        // 2. Visualizzazione Statistiche
        log("\n--- Statistiche Iniziali ---");
        log(manager.getStats().stringTaskStats());

        // 3. Processamento Task più urgente dalla PriorityQueue
        log("\n--- Processamento Task Urgente ---");
        Task urgente = manager.processNextTask();
        if (urgente != null) {
            log("Task in lavorazione: " + urgente);
        }

        // 4. Completamento Task tramite ID e Gestione Eccezione
        log("\n--- Completamento Task ID #2 ---");
        try {
            manager.completeTask(2);
            log("Task #2 segnato come COMPLETATO.");
        } catch (TaskNotFoundException e) {
            log("[ERRORE COMPLETAMENTO]: " + e.getMessage());
        }

        // 5. Statistiche Aggiornate
        log("\n--- Statistiche Finali ---");
        log(manager.getStats().stringTaskStats());

        new MainTaskManager();
    }
}
