package com.zidane.taskmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Manages a collection of {@link Task} instances.  Provides simple CRUD
 * operations and deliberately contains a bug in the delete method to
 * demonstrate bug tracking and fixing through Jira and Git.
 */
public class TaskManager {

    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    /**
     * Adds a new task with the given title and description.
     *
     * @param title       the task title
     * @param description the task description
     * @return the created task
     */
    public Task addTask(String title, String description) {
        Task task = new Task(nextId++, title, description);
        tasks.add(task);
        return task;
    }

    /**
     * Returns an unmodifiable view of all tasks.
     *
     * @return list of tasks
     */
    public List<Task> getAllTasks() {
        return Collections.unmodifiableList(tasks);
    }

    /**
     * Finds a task by id.
     *
     * @param id the task id
     * @return optional containing the task if found, empty otherwise
     */
    public Optional<Task> getTaskById(int id) {
        return tasks.stream().filter(t -> t.getId() == id).findFirst();
    }

    /**
     * Updates the status of a task.  Returns true if the task was found and
     * updated, false otherwise.
     *
     * @param id       the task id
     * @param newStatus the desired status
     * @return true if updated, false if no task existed
     */
    public boolean updateTaskStatus(int id, TaskStatus newStatus) {
        Optional<Task> taskOpt = getTaskById(id);
        if (taskOpt.isPresent()) {
            taskOpt.get().setStatus(newStatus);
            return true;
        }
        return false;
    }

    /**
     * Deletes a task by id and returns true if the deletion succeeded.  There
     * is an intentional bug here: rather than finding the task in the list
     * by its identifier, the method treats the id as a list index.  This
     * bug is recorded as a Jira issue and is fixed in a separate branch.
     *
     * @param id the task id
     * @return true if a task was removed, false otherwise
     */
    public boolean deleteTaskById(int id) {
        // Deliberate bug: uses the id as an index into the list instead of
        // searching by task.getId().  This means deleting task 1 will remove
        // the second element if it exists.
        if (id < 0 || id >= tasks.size()) {
            return false;
        }
        tasks.remove(id);
        return true;
    }
}