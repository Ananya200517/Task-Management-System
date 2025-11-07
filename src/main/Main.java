package main;

import managers.TaskManager;
import tasks.Task;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        TaskManager tm = new TaskManager();
        Scanner sc = new Scanner(System.in);
        Stack<Runnable> undoStack = new Stack<>();

        while (true) {
            System.out.println("\nTASK MANAGER MENU");
            System.out.println("1. Register User");
            System.out.println("2. Add Task");
            System.out.println("3. Delete Task");
            System.out.println("4. Edit Task");
            System.out.println("5. Show Tasks by Priority");
            System.out.println("6. Undo Last Operation");
            System.out.println("7. Exit");
            System.out.print("Enter option: ");
            int choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("User ID: ");
                    String uid = sc.nextLine();
                    System.out.print("Name: ");
                    String uname = sc.nextLine();
                    if (tm.registerUser(uid, uname)) {
                        System.out.println("User registered.");
                    } else {
                        System.out.println("User already exists.");
                    }
                    break;

                case 2:
                    System.out.print("User ID: ");
                    uid = sc.nextLine();
                    System.out.print("Task ID: ");
                    String tid = sc.nextLine();
                    System.out.print("Task Name: ");
                    String tname = sc.nextLine();
                    System.out.print("Due Date (YYYY-MM-DD): ");
                    String due = sc.nextLine();
                    System.out.print("Priority (1–5): ");
                    int priority = sc.nextInt(); sc.nextLine();

                    Task task = new Task(tid, tname, due, priority);
                    if (tm.addTaskToUser(uid, task)) {
                        undoStack.push(() -> tm.deleteTaskFromUser(uid, tid));
                        System.out.println("Task added.");
                    } else {
                        System.out.println("User not found.");
                    }
                    break;

                case 3:
                    System.out.print("User ID: ");
                    uid = sc.nextLine();
                    System.out.print("Task ID to delete: ");
                    tid = sc.nextLine();
                    Task deleted = tm.getTask(uid, tid);
                    if (tm.deleteTaskFromUser(uid, tid)) {
                        undoStack.push(() -> tm.addTaskToUser(uid, deleted));
                        System.out.println("Task deleted.");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;

                case 4:
                    System.out.print("User ID: ");
                    uid = sc.nextLine();
                    System.out.print("Task ID to edit: ");
                    tid = sc.nextLine();
                    Task original = tm.getTask(uid, tid);
                    if (original != null) {
                        Task oldCopy = new Task(original.getId(), original.getName(), original.getDueDate(), original.getPriority());

                        System.out.print("New Name: ");
                        String newName = sc.nextLine();
                        System.out.print("New Due Date: ");
                        String newDate = sc.nextLine();
                        System.out.print("New Priority (1–5): ");
                        int newPriority = sc.nextInt(); sc.nextLine();

                        tm.editTask(uid, tid, newName, newDate, newPriority);
                        undoStack.push(() -> tm.editTask(uid, tid, oldCopy.getName(), oldCopy.getDueDate(), oldCopy.getPriority()));
                        System.out.println("Task updated.");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;

                case 5:
                    System.out.print("User ID: ");
                    uid = sc.nextLine();
                    tm.printTasksByPriority(uid);
                    break;

                case 6:
                    if (!undoStack.isEmpty()) {
                        undoStack.pop().run();
                        System.out.println("Last action undone.");
                    } else {
                        System.out.println("Nothing to undo.");
                    }
                    break;

                case 7:
                    System.out.println("\nFinal Task Report:");
                    tm.printAllTasks();
                    System.out.println("Exiting.");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}


