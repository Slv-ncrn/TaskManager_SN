package it;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

import it.Enumeration.TaskStatus;
import it.TaskExcep.TaskNotFoundException;

public class TaskManager {

    private List<Task> taskList;
    private final Map<String, Set<Task>> userAssigment;
    private final Queue<Task> pedingQueue;

    public TaskManager() {
        this.taskList = new ArrayList<>();
        this.userAssigment = new HashMap<>();
        this.pedingQueue =  new PriorityQueue<>(); //una cosa contenente i tasks aggiunti
    }

    /**
     * Add the {@param task } on the taskList and the pedigeQueue
     * @param task to add
     * @return {@code true} if the task adddes, else {@code false}
     */
    public boolean addTask(Task task) {
        if (this.taskList.isEmpty()) {
            this.taskList.add(task);
            this.pedingQueue.add(task);
            return true;
        }
        else {
            for (Task t : taskList) {
                if (t.getId() == task.getId()) {
                    return false;
                }
            }
        }
        this.pedingQueue.add(task);
        this.taskList.add(task);
        return true;
    }
    public void completeTask(int id) throws TaskNotFoundException{
        final Task t = getTaskById(id);
        t.markAsComplete();
    }


    /**
     * Assign a new task to the {@key user }
     * @param username the key of the hashmap
     * @param task the task to assign to the {@value Set<Task>} of the {@key username}
     * @return {@code true} if the task assigned, else {@code false}
     */
    public boolean assignTaskToUser(String username, Task task) {
        Set<Task> newSet = new HashSet<>(List.of(task));
        if (!this.userAssigment.containsKey(username)) {
            this.userAssigment.put(username, newSet);
            return true;
        }
        Set<Task> oldTasks = this.userAssigment.get(username);
        newSet.addAll(oldTasks);
        this.userAssigment.put(username, newSet);
        return false;
    }

    /**
     * Getter for the tasks based on the username
     * @param username
     * @return list of the tasks of the user
     */
    public List<Task> getTasksForUser(String username) {
        if (!this.userAssigment.containsKey(username)) {
            return null;
        }
        List<Task> array = new ArrayList<>(this.userAssigment.get(username));
        return array;
    }

    /**
     * Getter task based on the {@param id }, if not present {@throws TaskNotFoundException }
     * @param id of the task
     * @return the task with the same id
     * @throws TaskNotFoundException if the task is not found
     */
    public Task getTaskById(int id) throws TaskNotFoundException {
        for (Task t : taskList) {
            if (t.getId() == id) {
                return t;
            }
        }
        throw new TaskNotFoundException(id);
    }

    /**
     * Method that generate a Set of tags from the {@tasklist}
     * @return Set<String> from task.getTags()
     */
    public Set<String> getAllUniqueTags() {
        Set<String> tagList = new HashSet<>();
        for (Task task : taskList) {
            tagList.addAll(task.getTags());

        }
        return tagList;
    }
    public void removeTasksWithLowPriority(int minPriority) {
        Iterator<Task> it1 = this.taskList.iterator();
        
        while (it1.hasNext()) {
            Task item = it1.next();
            if(item.getPriority() < minPriority) {
                it1.remove();
            }
        }
        for (Set<Task> userTasks : this.userAssigment.values()) {
            Iterator<Task> it2 = userTasks.iterator();
            while (it2.hasNext()) {
                Task item2 = it2.next();
                if (item2.getPriority() < minPriority) {
                    it2.remove();
                }
            }
        }
    }
    public List<Task> getSortedTasks(){
        List<Task> sortedList = new ArrayList<>(this.taskList);
        sortedList.sort(null);
        return sortedList;
    }
    public List<Task> getSortedTasks(Comparator<Task> comparator) {
        List<Task> sortedList = new ArrayList<>(this.taskList);
        sortedList.sort(comparator);
        return sortedList;
    }
    
    /**
     * Extract the task most urgent
     * @return the task with the highest priority, else null if empty
     */
    public final Task processNextTask() {
        return this.pedingQueue.poll();
        /*
        [[IF pedingQueue WAS A SIMPLE QUEUE]]
        if (this.pedingQueue == null) { 
            return null;
        }
        Task urgentTask = this.pedingQueue.poll();
        for (int i = 0; i < this.pedingQueue.size() - 1; i++) {
            Task actualTask = this.pedingQueue.poll();
            if (urgentTask.getPriority() > actualTask.getPriority()) {
                this.pedingQueue.add(urgentTask);
                urgentTask = actualTask;
            }
            this.pedingQueue.add(actualTask);
        }
        return urgentTask;
        */
    }

    /**
     * Import a list of task on the taskList
     * @param srcList
     */
    public void importTasks(List<? extends Task> srcList) {
        for (Task task : srcList) {
            this.addTask(task);
        }
    }
    /**
     * Export all the task from the taskList that has a priority lower than the {@param maxPriority }
     * @param destList the list of the task to extract
     * @param maxPriority is the seeling for the priority of the tasks
     */
    public void exportHighPriorityTasks(List<? super Task> destList, int maxPriority) {
        for (Task t : taskList) { 
            if (t.getPriority() <= maxPriority) {
                destList.add(t);
            }
        }
    }

    /**
     * Method that sort the {@taskList} based on the {@taskList.getTitle} lenght
     * @return {@taskList} sorted by title lenght
     */
    public List<Task> getTasksSortedByTitle() {
        List<Task> sorted = new ArrayList<>(this.taskList);
        Collections.sort(sorted, new Comparator<Task>() {
            @Override 
            public int compare(Task t1, Task t2){
                return Integer.compare(t1.getTitle().length(), t2.getTitle().length());
            }
        });
        return sorted;
    }

    /**
     * Method that give the stats info of the {@taskList }
     * @return new TastStats
     */
    public TaskStats getStats(){
        int count = 0;
        for (Task task : taskList) {
            if (task.getStatus().equals(TaskStatus.COMPLETED)) {
                count++;
            }
        }
        return new TaskStats(count);
    }

    /**
     * Static nested class that contains the total completed task and the one who need to be completed
     */
    public class TaskStats {
        private int totalTasks;
        private int completedTasks;

        public TaskStats(final int completed) {
            this.totalTasks = TaskManager.this.taskList.size();
            this.completedTasks = completed;
        }
        /**
         * Method that returns a string with the info on the stats of all the tasks
         * @return the {@param totalTasks } and {@param completedTasks } in string format
         */
        public String stringTaskStats() {
            return "[Total Tasks]: " + this.totalTasks +
                        "\n[Completed tasks]: " + this.completedTasks;
        }
    }
}
