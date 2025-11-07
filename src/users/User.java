package users;

import tasks.Task;
import java.util.ArrayList;
import java.util.List;

public class User {
    private String id;
    private String name;
    private List<Task> taskList;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
        this.taskList = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<Task> getTaskList() { return taskList; }

    public void addTask(Task task) {
        taskList.add(task);
    }

    public void removeTask(String taskId) {
        taskList.removeIf(task -> task.getId().equals(taskId));
    }

    public Task findTaskById(String taskId) {
        for (Task task : taskList) {
            if (task.getId().equals(taskId)) return task;
        }
        return null;
    }

    @Override
    public String toString() {
        return "User[" + id + "] " + name;
    }
}

