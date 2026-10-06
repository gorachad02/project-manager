package org.team.projectmanager.task.events;

import java.time.Instant;
import java.util.Set;
import org.team.projectmanager.common.vo.UserId;

public record TaskCreatedEvent(
        String taskTitle,
        Set<UserId> assignees,
        Instant timestamp
) {
}
