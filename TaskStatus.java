package com.zidane.taskmanager;

/**
 * Enumeration of the possible statuses for a {@link Task}.
 *
 * <p>The task manager recognises three states: a task may be freshly
 * created and awaiting work (TODO), actively in progress (IN_PROGRESS), or
 * finished (DONE).  The console UI lets users change the status of a
 * task through commands.
 */
public enum TaskStatus {
    /** The task has been created but work has not yet started. */
    TODO,

    /** Work is currently being undertaken on the task. */
    IN_PROGRESS,

    /** The task has been completed. */
    DONE
}