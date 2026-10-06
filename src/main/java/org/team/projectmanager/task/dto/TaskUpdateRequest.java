package org.team.projectmanager.task.dto;

import java.util.Set;

public record TaskUpdateRequest(
        String title,
        String description,
        String progress,
        String taskGroup,
        Set<String> assignees
) {

}
