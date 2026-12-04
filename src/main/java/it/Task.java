package it;

import java.util.Objects;
import java.util.HashSet;
import java.util.Set;
import it.TaskExcep.InvalidPriorityException;
import it.Enumeration.TaskStatus;
import  it.annotation.NotNull;


/**
 * Task
 */
public class Task implements Comparable<Task>{
    private static final String MSG = "[ERRORE] La priorita' deve essere compresa tra 1 e 5";

    @NotNull private TaskStatus status;
    private final int id;
    @NotNull private final String title;
    private int priority;
    private final Set<String> tags;
    
    public Task(final int id, final String title, int priority) throws InvalidPriorityException{
        this.id = id;
        this.title = title;
        this.tags = new HashSet<>();
        if (priority < 1 || priority > 5) {
            throw new InvalidPriorityException(MSG);
        }
        this.priority = priority;
        this.status = TaskStatus.TODO;
    }

    //Getters
    public final int getId() {
        return id;
    }
    public final String getTitle() {
        return title;
    }
    public final int getPriority() {
        return priority;
    }
    public final Set<String> getTags() {
        return new HashSet<>(tags);
    }
    public final TaskStatus getStatus(){
        return this.status;
    }

    // add and remove tags from this tasks
    public boolean addTags(String tag) {
        return this.tags.add(tag);
    }
    public boolean removeTags(String tag) {
        return this.tags.remove(tag);
    }

    /**
     * Method that change the task status
    */
    public void markAsComplete() {
        this.status = TaskStatus.COMPLETED;
    }

    @Override 
    public int compareTo(Task other) {
        int priorityCompare = Integer.compare(other.getPriority(), getPriority());
        if (priorityCompare != 0) {
            return priorityCompare;
        }
        else {
            return getTitle().compareTo(other.getTitle());
        }

    }
    @Override 
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (this.getClass() == obj.getClass() && obj != null) {
            Task objTask = (Task) obj;
            if (getId() == objTask.getId()) {
                return true;
            }
        }
        return false;
    }
    @Override 
    public int hashCode() {
        return Objects.hash(getId());
    }

    //Override mothod toString for this task
     @Override 
     public String toString() {
        return "[" + getId() + "] " + getTitle() + " (Priorità: " + getPriority() + ") - Tag: [" + getTags() + "]";
     }

     public static String getMsg() {
         return MSG;
     }

     public void setStatus(TaskStatus status) {
         this.status = status;
     }

     public void setPriority(int priority) {
         this.priority = priority;
     }
}
