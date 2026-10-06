package org.team.projectmanager.comments.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.Set;

public record CommentRequest(
        @NotBlank
        String message,
        Set<String> taggedUsers
) {

}
