package org.team.projectmanager.task.dto;

import java.time.Instant;
import java.util.Set;

public record TaskResponse(
        Long taskId,
        String title,
        String description,
        Long projectId,
        String taskGroup,
        String author,
        Set<String> assignees,
        Instant createdAt,
        String progress
) {

}
