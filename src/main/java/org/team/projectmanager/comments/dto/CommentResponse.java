package org.team.projectmanager.comments.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.time.Instant;
import java.util.Set;

@JsonInclude(value = Include.NON_EMPTY)
public record CommentResponse(
        Long id,
        String user,
        String message,
        Set<String> taggedUsers,
        Instant createdAt
) {

}
