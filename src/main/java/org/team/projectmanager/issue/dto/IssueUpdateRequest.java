package org.team.projectmanager.issue.dto;

import org.team.projectmanager.issue.IssuePriority;
import org.team.projectmanager.issue.IssueType;

public record IssueUpdateRequest(
        String newTitle,
        String description,
        IssueType issueType,
        IssuePriority priority
) {

}
