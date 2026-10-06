package org.team.projectmanager.issue.dto;

import java.time.Instant;
import org.team.projectmanager.issue.IssuePriority;
import org.team.projectmanager.issue.IssueStatus;
import org.team.projectmanager.issue.IssueType;

public record IssueResponse(
        Long id,
        Long projectId,
        Instant createdAt,
        String issuedBy,
        IssueType issueType,
        String description,
        IssueStatus status,
        IssuePriority issuePriority
) {

}
