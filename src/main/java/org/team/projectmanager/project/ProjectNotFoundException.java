package org.team.projectmanager.project;

import org.team.projectmanager.common.exceptions.NotFoundException;

public class ProjectNotFoundException extends NotFoundException {

    public ProjectNotFoundException(String message) {
        super(message);
    }

    public static ProjectNotFoundException notFoundException(long value) {
        return new ProjectNotFoundException("Project not found for " + value);
    }
}
