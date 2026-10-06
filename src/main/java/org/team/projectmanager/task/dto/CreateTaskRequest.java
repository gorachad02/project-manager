package org.team.projectmanager.task.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Set;

public record CreateTaskRequest(
        @NotBlank String title,
        @NotBlank String description,
        @NotBlank String taskGroup,
        @NotNull Set<String> assignees
) {

}
