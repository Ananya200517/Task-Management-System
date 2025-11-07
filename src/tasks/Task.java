package tasks;

import java.util.ArrayList;
import java.util.List;

public class Task {
    private String id;
    private String name;
    private String dueDate;
    private int priority;
    private List<String> dependencies;

    public Task(String id, String name, String dueDate, int priority) {
        this.id = id;
        this.name = name;
        this.dueDate = dueDate;
        this.priority = priority;
        this.dependencies = new ArrayList<>();
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDueDate() { return dueDate; }
    public int getPriority() { return priority; }
    public List<String> getDependencies() { return dependencies; }

    // Setters - ADD THESE
    public void setName(String name) {
        this.name = name;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    // Dependency management
    public void addDependency(String taskId) {
        if (!dependencies.contains(taskId)) {
            dependencies.add(taskId);
        }
    }

    public void removeDependency(String taskId) {
        dependencies.remove(taskId);
    }

    @Override
    public String toString() {
        return "Task[" + id + "] " + name + " | Due: " + dueDate + " | Priority: " + priority;
    }
}


