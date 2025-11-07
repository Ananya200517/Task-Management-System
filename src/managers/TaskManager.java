package managers;

import tasks.Task;
import users.User;

import java.util.*;

public class TaskManager {
    private HashMap<String, User> users;
    private HashSet<String> userIds;
    private PriorityQueue<Task> taskQueue;

    public TaskManager() {
        users = new HashMap<>();
        userIds = new HashSet<>();
        taskQueue = new PriorityQueue<>(Comparator.comparingInt(Task::getPriority));
    }

    // Register a new user
    public boolean registerUser(String id, String name) {
        if (userIds.contains(id)) return false;
        User newUser = new User(id, name);
        userIds.add(id);
        users.put(id, newUser);
        return true;
    }

    // Add task to user
    public boolean addTaskToUser(String userId, Task task) {
        User user = users.get(userId);
        if (user == null) return false;
        user.addTask(task);
        taskQueue.offer(task);
        return true;
    }

    // Delete task from user
    public boolean deleteTaskFromUser(String userId, String taskId) {
        User user = users.get(userId);
        if (user == null) return false;

        Task toDelete = user.findTaskById(taskId);
        if (toDelete == null) return false;

        user.removeTask(taskId);
        taskQueue.remove(toDelete);
        return true;
    }

    // Get task object (for undo/edit)
    public Task getTask(String userId, String taskId) {
        User user = users.get(userId);
        if (user == null) return null;
        return user.findTaskById(taskId);
    }

    // Edit a task’s details
    public boolean editTask(String userId, String taskId, String newName, String newDate, int newPriority) {
        Task task = getTask(userId, taskId);
        if (task == null) return false;

        // Remove and re-add to update priority queue order
        taskQueue.remove(task);
        task.setName(newName);
        task.setDueDate(newDate);
        task.setPriority(newPriority);
        taskQueue.offer(task);
        return true;
    }

    // Print all tasks of a user sorted by priority
    public void printTasksByPriority(String userId) {
        User user = users.get(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        List<Task> sorted = new ArrayList<>(user.getTaskList());
        sorted.sort(Comparator.comparingInt(Task::getPriority));
        System.out.println("Tasks for user " + user.getName() + " (sorted by priority):");
        for (Task t : sorted) {
            System.out.println(String.format("  - Task ID: %s | Name: %s | Due: %s | Priority: %d",
                    t.getId(), t.getName(), t.getDueDate(), t.getPriority()));
        }
    }

    // Print final report of all tasks for all users sorted by priority
    public void printAllTasks() {
        if (users.isEmpty()) {
            System.out.println("No users or tasks to report.");
            return;
        }

        System.out.println("\n===== FINAL TASK REPORT =====");
        for (User user : users.values()) {
            System.out.println("User: " + user.getName());
            List<Task> tasks = new ArrayList<>(user.getTaskList());

            if (tasks.isEmpty()) {
                System.out.println("  No tasks.");
            } else {
                tasks.sort(Comparator.comparingInt(Task::getPriority));
                for (Task task : tasks) {
                    System.out.println(String.format("  - Task ID: %s | Name: %s | Due: %s | Priority: %d",
                            task.getId(), task.getName(), task.getDueDate(), task.getPriority()));
                }
            }
            System.out.println();
        }
        System.out.println("=============================");
    }

    // Get user object (optional)
    public User getUser(String userId) {
        return users.get(userId);
    }
}



