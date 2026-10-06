package org.team.projectmanager.issue.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.team.projectmanager.issue.IssuePriority;
import org.team.projectmanager.issue.IssueType;

public record IssueCreateRequest(
        @NotBlank String title,
        @NotBlank String description,
        @NotNull IssueType type,
        @NotNull IssuePriority priority
) {

}
