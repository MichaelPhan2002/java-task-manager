package service;

import model.Priority;
import model.Task;
import model.TaskStatus;

import java.util.ArrayList;
import java.util.List;

// Manages the list of tasks and provides methods for adding,
// deleting, editing, completing, and filtering tasks.
public class TaskManager {
    private final List<Task> tasks;

    // Creates an empty task manager.
    public TaskManager() {
        this.tasks = new ArrayList<>();
    }

    // Adds a new task to the task list.
    // Throws an exception if the task is null.
    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        tasks.add(task);
    }

    // Deletes a task from the task list.
    // Throws an exception if the task is null.
    public void deleteTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        tasks.remove(task);
    }

    // Edits the title, description, and priority of an existing task.
    public void editTask(Task task, String newTitle, String newDescription, Priority newPriority) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }

        task.setTitle(newTitle);
        task.setDescription(newDescription);
        task.setPriority(newPriority);
    }

    // Marks an existing task as complete.
    public void markTaskComplete(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        task.markComplete();
    }

    // Marks an existing task as incomplete.
    public void markTaskIncomplete(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        task.markIncomplete();
    }

    // Returns a copy of all tasks so the original list stays protected.
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    // Returns only tasks that match the selected status.
    public List<Task> filterByStatus(TaskStatus status) {
        List<Task> result = new ArrayList<>();

        for (Task task : tasks) {
            if (task.getStatus() == status) {
                result.add(task);
            }
        }

        return result;
    }

    // Returns only tasks that match the selected priority.
    public List<Task> filterByPriority(Priority priority) {
        List<Task> result = new ArrayList<>();

        for (Task task : tasks) {
            if (task.getPriority() == priority) {
                result.add(task);
            }
        }

        return result;
    }

    // Replaces the current task list with a new list, usually after loading from a file.
    public void replaceTasks(List<Task> newTasks) {
        tasks.clear();

        if (newTasks != null) {
            tasks.addAll(newTasks);
        }
    }

    // Searches for tasks whose title contains the given keyword.
    public List<Task> searchByTitle(String keyword) {
        List<Task> result = new ArrayList<>();

        if (keyword == null) {
            return result;
        }

        for (Task task : tasks) {
            if (task.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(task);
            }
        }

        return result;
    }
}