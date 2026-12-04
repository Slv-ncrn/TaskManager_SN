package it;
import java.util.Comparator;

public class TaskTagCountComparator implements Comparator<Task>{

    public int compare(final Task t1, final Task t2) {
        return Integer.compare(t2.getTags().size(), t1.getTags().size());
    }
    
}
