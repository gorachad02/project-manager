package org.team.projectmanager.issue;

import java.time.Instant;
import java.util.Objects;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;
import org.team.projectmanager.common.vo.UserId;

@Table("task_issues")
class Issue {

    @Id
    private final IssueId id;
    private final Long projectId;
    private final Long taskId;
    private final Instant createdAt;
    private final UserId issuedBy;
    private IssueTitle title;
    private IssueType type;
    private String description;
    private Instant updatedAt;
    private IssueStatus status;
    private IssuePriority priority;

    @Version
    @Nullable
    private Long version;

    Issue(IssueId id, IssueTitle title, Long projectId, Long taskId, Instant createdAt, UserId issuedBy, IssueType type,
            String description, Instant updatedAt, IssueStatus status, IssuePriority priority,
            @Nullable Long version) {
        this.id = id;
        this.title = title;
        this.projectId = projectId;
        this.taskId = taskId;
        this.createdAt = createdAt;
        this.issuedBy = issuedBy;
        this.type = type;
        this.description = description;
        this.updatedAt = updatedAt;
        this.status = status;
        this.priority = priority;
        this.version = version;
    }

    static Issue create(Long projectId, Long taskId, UserId issuedBy, IssueType issueType, IssueTitle title,
            String description, IssuePriority issuePriority) {

        Instant now = Instant.now();
        return new Issue(IssueId.generate(),
                         title,
                         projectId,
                         taskId,
                         now,
                         issuedBy,
                         issueType,
                         description,
                         now,
                         IssueStatus.OPEN,
                         issuePriority,
                         null);
    }

    void updateDetails(IssueTitle title, IssueType issueType, String description, IssuePriority issuePriority) {
        if (this.status == IssueStatus.CLOSED)
            throw new IllegalStateException("Cannot update closed issues");

        this.type = issueType;
        this.description = description;
        this.priority = issuePriority;
        this.updatedAt = Instant.now();
    }

    void closeIssue() {
        if (this.status == IssueStatus.CLOSED)
            throw new IllegalStateException("Issue of id " + id.value() + " already closed");
        this.status = IssueStatus.CLOSED;
        this.updatedAt = Instant.now();
    }

    IssueId getId() {
        return id;
    }

    IssueTitle getTitle() {
        return title;
    }

    Long getProjectId() {
        return projectId;
    }

    Long getTaskId() {
        return taskId;
    }

    Instant getCreatedAt() {
        return createdAt;
    }

    UserId getIssuedBy() {
        return issuedBy;
    }

    IssueType getType() {
        return type;
    }

    String getDescription() {
        return description;
    }

    Instant getUpdatedAt() {
        return updatedAt;
    }

    IssueStatus getStatus() {
        return status;
    }

    IssuePriority getPriority() {
        return priority;
    }

    @Nullable Long getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Issue that))
            return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

