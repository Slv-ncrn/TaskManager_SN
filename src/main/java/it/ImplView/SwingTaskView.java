package it.ImplView;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.awt.*;

import javax.swing.*;

import it.Task;
import it.View.TaskView;
import it.View.TaskViewObserver;

public class SwingTaskView implements TaskView{
    
    private TaskViewObserver observer;
    private final JFrame frame = new JFrame("TaskManager.v0.1");


    // Componenti salvati come campi per poterli leggere/aggiornare nei metodi

    private final JTextArea taskArea = new JTextArea();
    private final JTextField titleField = new JTextField(15);
    private final JTextField priorityField = new JTextField(3);
    private final JTextField idField = new JTextField(4);
    private final JLabel statusLabel = new JLabel("Pronto");

    private List<String> cacheList = new ArrayList<>();

    public SwingTaskView() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 900);
        frame.getContentPane().setLayout(new BorderLayout(30, 30));
        // NORTH: inserimento nuovo task
        final JPanel pNorth = new JPanel(new FlowLayout(FlowLayout.LEFT));
        final JButton buttonAdd = new JButton("Aggiungi task");

        pNorth.add(new JLabel("Titolo:"));
        pNorth.add(titleField);
        pNorth.add(new JLabel("Priorità (1-5):"));
        pNorth.add(priorityField);
        pNorth.add(buttonAdd);

        // CENTER: area elenco task con scrollbar
        taskArea.setEditable(false);
        final JScrollPane scroll = new JScrollPane(taskArea);

        // SOUTH: completamento task + stato
        final JPanel pSouth = new JPanel(new FlowLayout(FlowLayout.LEFT));
        final JButton buttonComplete = new JButton("Completa ID");

        pSouth.add(new JLabel("ID:"));
        pSouth.add(idField);
        pSouth.add(buttonComplete);
        pSouth.add(statusLabel);

        // Aggiunta dei pannelli alla finestra
        frame.add(pNorth, BorderLayout.NORTH);
        frame.add(scroll, BorderLayout.CENTER);
        frame.add(pSouth, BorderLayout.SOUTH);

        buttonAdd.addActionListener(e -> {
            String title = this.titleField.getText();
            try {
                int priorityTask = Integer.parseInt(this.priorityField.getText());
                observer.addTask(title, priorityTask);
            } catch (NumberFormatException ex) {
                this.showError(ex.getMessage());
            }
            
        });

        buttonComplete.addActionListener(e -> {
            try {
                int priorityTask = Integer.parseInt(this.priorityField.getText());
                observer.completeTask(priorityTask);
                this.cacheList.remove(priorityTask);
            } catch (NumberFormatException ex) {
                this.showError(ex.getMessage());
            }
        });
    }

    @Override 
    public void start() {
        this.frame.setVisible(true);
    }
    public void setObserver(TaskViewObserver observer) {
        this.observer = observer;
    }
    public void updateTaskList(List<Task> tasks) {
        this.cacheList.addAll(cacheList);
        String show = "";
        for (String s : this.cacheList) {
            show = "\t- " + s + "\n"; 
        }
        this.taskArea.setText(show);
    }
    public void showError(String msg) {
        JOptionPane.showMessageDialog(frame, "[ERROR] -> " + msg);
    }
    public void showStatus(String status) {
        this.statusLabel.setText(status);
    }


    // TEMPORANEO - DA ELIMINARE
    public static void main(String[] args) {
        new SwingTaskView().start();
    }
}
