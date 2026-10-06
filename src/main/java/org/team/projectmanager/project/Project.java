package org.team.projectmanager.project;

import static org.team.projectmanager.common.Verifier.blankCheck;

import jakarta.annotation.Nullable;
import java.time.Instant;
import java.util.Objects;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;
import org.team.projectmanager.common.vo.UserId;

@Table("projects")
final class Project {

    @Id
    private final ProjectId id;
    private ProjectTitle title;
    private String description;
    private final UserId createdBy;
    private final Instant createdAt;
    private Instant updatedAt;

    @Version @Nullable
    private final Long version;

    Project(ProjectId id, ProjectTitle title, String description, UserId createdBy, Instant createdAt, Instant updatedAt,
            @Nullable Long version) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.version = version;
    }

    public static Project create(ProjectTitle title,String description, UserId createdBy) {
        blankCheck("description", description);
        Instant now = Instant.now();
        return new Project(ProjectId.generate(), title, description, createdBy ,now, now, null);
    }

    public void update(ProjectTitle title, String description) {
        blankCheck("description", description);

        this.title = title;
        this.description = description;
        this.updatedAt= Instant.now();
    }

    ProjectId getId() {
        return id;
    }

    ProjectTitle getTitle() {
        return title;
    }

    String getDescription() {
        return description;
    }

    UserId getCreatedBy() {
        return createdBy;
    }

    Instant getCreatedAt() {
        return createdAt;
    }

    Instant getUpdatedAt() {
        return updatedAt;
    }

    @Nullable
    Long getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Project project))
            return false;
        return Objects.equals(id, project.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
