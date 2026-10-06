package org.team.projectmanager.task;

import static org.team.projectmanager.common.Verifier.blankCheck;
import static org.team.projectmanager.common.Verifier.nullCheck;
import static org.team.projectmanager.common.Verifier.validateAlphaNumericString;

import java.time.Instant;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import org.jspecify.annotations.Nullable;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.domain.AbstractAggregateRoot;
import org.springframework.data.relational.core.mapping.Table;
import org.team.projectmanager.common.vo.UserId;
import org.team.projectmanager.task.events.TaskCreatedEvent;

@Table("project_tasks")
final class Task extends AbstractAggregateRoot<Task> {

    @Id
    private final TaskId id;
    private final Long projectId;
    private final Instant createdAt;
    private final UserId createdBy;
    private @Nullable Set<UserId> assignees;

    @Version
    private @Nullable Long version;

    private TaskTitle title;
    private String description;
    private TaskProgress progress;
    private String taskGroup;
    private Instant updatedAt;

    Task(TaskId id, Long projectId, TaskTitle title, String description, Instant createdAt, TaskProgress progress,
            String taskGroup, UserId createdBy, @Nullable Set<UserId> assignees, Instant updatedAt, @Nullable Long version) {
        this.id = id;
        this.projectId = projectId;
        this.createdBy = createdBy;
        this.title = title;
        this.description = description;
        this.createdAt = createdAt;
        this.progress = progress;
        this.taskGroup = taskGroup;
        this.assignees = assignees ;
        this.updatedAt = updatedAt;
        this.version = version;
    }

    static Task create(TaskTitle title, Long projectId, String description, String taskGroup, UserId createdBy ,Set<UserId> assignees) {
        nullCheck("Title", title);
        blankCheck("Task Description", description);
        validateAlphaNumericString(taskGroup, "Task Group");
        nullCheck("Assignees", assignees);
        Instant now = Instant.now();

        var task = new Task(TaskId.generate(),
                            projectId,
                            title,
                            description,
                            now,
                            TaskProgress.OPEN,
                            taskGroup,
                            createdBy,
                            !assignees.isEmpty() ? Set.copyOf(assignees) : null,
                            now,
                            null);
        task.registerEvent(new TaskCreatedEvent(task.getTitle().value(), task.assignees, Instant.now()));
        return task;
    }

    void updateDetails(TaskTitle title, String description, String taskGroup) {
        nullCheck("Title", title);
        blankCheck("Task Description", description);
        validateAlphaNumericString(taskGroup, "Task Group");
        this.title = title;
        this.description = description;
        this.taskGroup = taskGroup;
        this.updatedAt = Instant.now();
    }

    void updateAssignees(Set<UserId> assignees) {
        nullCheck("Assignees", assignees);
        this.assignees = !assignees.isEmpty() ? Set.copyOf(assignees) : null;
        this.updatedAt = Instant.now();
    }

    void updateProgress(TaskProgress progress) {
        nullCheck("Task progress", progress);
        if (progress == TaskProgress.COMPLETE)
            throw new IllegalArgumentException("Can not change task state to COMMPLETE");

        this.progress = progress;
        this.updatedAt = Instant.now();
    }

    void markAsComplete() {
        this.progress = TaskProgress.COMPLETE;
        this.updatedAt = Instant.now();
    }

    TaskId getId() {
        return id;
    }

    Long getProjectId() {
        return projectId;
    }

    TaskTitle getTitle() {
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

    TaskProgress getProgress() {
        return progress;
    }

    Set<UserId> getAssignees() {
        return this.assignees == null ? Set.of() : this.assignees;
    }

    Instant getUpdatedAt() {
        return updatedAt;
    }

    String getTaskGroup() {
        return taskGroup;
    }

    @Nullable Long getVersion() {
        return version;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Task task))
            return false;
        return Objects.equals(id, task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
