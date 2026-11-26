package service;

import model.Priority;
import model.Task;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Note: This simple file format uses commas to separate fields,
// so task titles and descriptions should not contain commas.
public class TaskFileHandler {
    public void saveTasks(List<Task> tasks, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Task task : tasks) {
                writer.println(
                        task.getTitle() + "," +
                                task.getDescription() + "," +
                                task.getPriority() + "," +
                                task.getStatus() + "," +
                                task.getDueDate()
                );
            }
        }
    }

    public List<Task> loadTasks(String filename) throws IOException {
        List<Task> tasks = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length >= 5) {
                    String title = parts[0];
                    String description = parts[1];
                    Priority priority = Priority.valueOf(parts[2]);
                    LocalDate dueDate = LocalDate.parse(parts[4]);

                    Task task = new Task(title, description, priority, dueDate);

                    if (parts[3].equals("COMPLETE")) {
                        task.markComplete();
                    }

                    tasks.add(task);
                }
            }
        }

        return tasks;
    }
}