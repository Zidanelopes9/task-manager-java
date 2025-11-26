package com.zidane.taskmanager;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Entry point for the console application.  Presents a simple menu to the
 * user allowing them to list, create, update and delete tasks.  This
 * interactive program is deliberately minimal; its purpose is to exercise
 * the core domain classes and provide a small but real codebase for the
 * apprenticeship project.
 */
public class App {

    private static final TaskManager manager = new TaskManager();

    /**
     * Launches the console UI.  A while loop prompts the user for actions
     * until they choose to exit.
     *
     * @param args ignored
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        System.out.println("=== Simple Task Manager ===");
        while (running) {
            System.out.println();
            System.out.println("Choose an option:");
            System.out.println("1. List tasks");
            System.out.println("2. Add task");
            System.out.println("3. Update task status");
            System.out.println("4. Delete task");
            System.out.println("5. Exit");
            System.out.print("Selection: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> listTasks();
                case "2" -> addTask(scanner);
                case "3" -> updateTaskStatus(scanner);
                case "4" -> deleteTask(scanner);
                case "5" -> running = false;
                default -> System.out.println("Unknown option, try again.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void listTasks() {
        if (manager.getAllTasks().isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        manager.getAllTasks().forEach(System.out::println);
    }

    private static void addTask(Scanner scanner) {
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Description: ");
        String description = scanner.nextLine().trim();
        try {
            Task task = manager.addTask(title, description);
            System.out.println("Created: " + task);
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating task: " + e.getMessage());
        }
    }

    private static void updateTaskStatus(Scanner scanner) {
        try {
            System.out.print("Task ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("New status (TODO, IN_PROGRESS, DONE): ");
            String statusStr = scanner.nextLine().trim().toUpperCase();
            TaskStatus status = TaskStatus.valueOf(statusStr);
            boolean updated = manager.updateTaskStatus(id, status);
            System.out.println(updated ? "Status updated." : "Task not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status. Valid values are TODO, IN_PROGRESS or DONE.");
        }
    }

    private static void deleteTask(Scanner scanner) {
        try {
            System.out.print("Task ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            boolean deleted = manager.deleteTaskById(id);
            System.out.println(deleted ? "Task deleted." : "Task not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        }
    }
}