package app;

import model.Priority;
import model.Task;
import service.TaskFileHandler;
import service.TaskManager;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

// Temporary console tester for the backend.
// The final project will use JavaFX for the user interface.
public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        TaskFileHandler fileHandler = new TaskFileHandler();

        Task task1 = new Task(
                "Finish CS 151 project",
                "Complete backend classes",
                Priority.HIGH,
                LocalDate.of(2026, 5, 11)
        );

        Task task2 = new Task(
                "Buy groceries",
                "Milk eggs rice",
                Priority.MEDIUM,
                LocalDate.of(2026, 5, 10)
        );

        manager.addTask(task1);
        manager.addTask(task2);
        manager.markTaskComplete(task1);

        System.out.println("All Tasks:");
        for (Task task : manager.getAllTasks()) {
            System.out.println(task);
        }

        System.out.println("\nHigh Priority Tasks:");
        for (Task task : manager.filterByPriority(Priority.HIGH)) {
            System.out.println(task);
        }

        System.out.println("\nSearch Results for 'project':");
        for (Task task : manager.searchByTitle("project")) {
            System.out.println(task);
        }

        try {
            fileHandler.saveTasks(manager.getAllTasks(), "tasks.txt");
            System.out.println("\nTasks saved to file.");

            List<Task> loadedTasks = fileHandler.loadTasks("tasks.txt");
            System.out.println("\nLoaded Tasks:");
            for (Task task : loadedTasks) {
                System.out.println(task);
            }
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}