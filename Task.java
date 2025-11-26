package com.zidane.taskmanager;

/**
 * A simple domain object representing a task.  Each task has a unique
 * identifier, a non‑blank title, an optional description and a status
 * indicating its current state.
 */
public class Task {

    private final int id;
    private String title;
    private String description;
    private TaskStatus status;

    /**
     * Constructs a new Task with the given id, title and description.  The
     * title must not be {@code null} or blank, otherwise an
     * {@link IllegalArgumentException} is thrown.
     *
     * @param id          the unique identifier for the task
     * @param title       the task title (cannot be null or blank)
     * @param description the task description (may be null)
     */
    public Task(int id, String title, String description) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = TaskStatus.TODO;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    /**
     * Updates the task's title.  Titles must remain non‑blank.  Passing
     * {@code null} or an empty string will result in an exception.
     *
     * @param title the new title for this task
     */
    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
    }

    /**
     * Updates the task's description.  Descriptions may be {@code null} or
     * blank – no validation is performed on this field.
     *
     * @param description the new description for this task
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Updates the task's status.
     *
     * @param status the new status
     */
    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", status=" + status +
                '}';
    }
}