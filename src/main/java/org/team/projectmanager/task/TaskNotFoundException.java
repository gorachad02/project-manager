package org.team.projectmanager.task;

import org.team.projectmanager.common.exceptions.NotFoundException;

class TaskNotFoundException extends NotFoundException {

    public TaskNotFoundException(String message) {
        super(message);
    }

    public static TaskNotFoundException notFoundException(long value) {
        return new TaskNotFoundException("Task not found for " + value);
    }
}
