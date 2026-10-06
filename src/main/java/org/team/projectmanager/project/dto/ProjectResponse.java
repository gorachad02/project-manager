package org.team.projectmanager.project.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.time.Instant;

@JsonInclude(value = Include.NON_EMPTY)
public record ProjectResponse(
        Long id,
        String name,
        String description,
        String createdBy,
        Instant createdAt,
        Instant updatedAt
) {

}
