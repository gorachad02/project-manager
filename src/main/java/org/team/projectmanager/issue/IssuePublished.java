package org.team.projectmanager.issue;

import java.time.Instant;
import java.util.UUID;

record IssuePublished(
        UUID eventId,
        String title,
        Instant timestamp
) {

}
