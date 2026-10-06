package org.team.projectmanager.comments;

import java.time.Instant;
import java.util.Objects;
import java.util.Set;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;
import org.team.projectmanager.common.vo.UserId;

@Table("comments")
final class Comment {

    @Id
    private final CommentId id;
    private final Long issueId;
    private final UserId userId;
    private String message;
    private final Instant createdAt;
    private Instant updatedAt;
    private @Nullable Set<UserId> taggedUsers;

    @Version
    private final @Nullable Long version;

    Comment(CommentId id, Long issueId, UserId userId, String message, Instant createdAt, Instant updatedAt,
            @Nullable Set<UserId> taggedUsers, @Nullable Long version) {
        this.id = id;
        this.issueId = issueId;
        this.userId = userId;
        this.message = message;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.taggedUsers = taggedUsers;
        this.version = version;
    }

    static Comment writeComment(Long issueId, UserId userId, String message, Set<UserId> taggedUsers) {
        Instant now = Instant.now();
        return new Comment(CommentId.generateId(),
                           issueId,
                           userId,
                           message,
                           now,
                           now,
                           !taggedUsers.isEmpty() ? Set.copyOf(taggedUsers) : null,
                           null);
    }

    void updateComment(String message, Set<UserId> taggedUsers) {
        this.message = message;
        this.taggedUsers = !taggedUsers.isEmpty() ? Set.copyOf(taggedUsers) : null;
        this.updatedAt = Instant.now();
    }

    @Id
    public CommentId getId() {
        return id;
    }

    public Long getIssueId() {
        return issueId;
    }

    public UserId getUserId() {
        return userId;
    }

    public String getMessage() {
        return message;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Set<UserId> getTaggedUsers() {
        return taggedUsers == null ? Set.of() : taggedUsers;
    }

    public @Nullable Long getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Comment comment))
            return false;
        return Objects.equals(id, comment.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
