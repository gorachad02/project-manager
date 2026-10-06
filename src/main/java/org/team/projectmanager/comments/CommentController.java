package org.team.projectmanager.comments;

import static org.team.projectmanager.common.Verifier.nullCheck;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.team.projectmanager.comments.dto.CommentRequest;
import org.team.projectmanager.comments.dto.CommentResponse;

@RestController
@RequestMapping("/api/v1")
class CommentController {

    private final CommentService service;

    CommentController(CommentService service) {
        this.service = service;
    }

    @PostMapping("/issues/{issueId}/comments")
    @ResponseStatus(value = HttpStatus.CREATED)
    public CommentResponse createComment(@PathVariable Long issueId, @RequestBody @Valid CommentRequest request) {
        nullCheck("Issue Id", issueId);
        return service.writeComment(issueId, request);
    }

    @GetMapping("/issues/{issueId}/comments")
    @ResponseStatus(value = HttpStatus.OK)
    public List<CommentResponse> getComments(@PathVariable Long issueId) {
        return service.getComments(issueId);
    }

    @GetMapping("/comments/{commentId}")
    @ResponseStatus(value = HttpStatus.OK)
    public CommentResponse getComment(@PathVariable Long commentId) {
        nullCheck("Comment id", commentId);
        return service.openComment(commentId);
    }

    @PutMapping("/comments/{commentId}")
    @ResponseStatus(value = HttpStatus.OK)
    public CommentResponse updateComment(@PathVariable Long commentId, @RequestBody @Valid CommentRequest request) {
        return service.updateComment(commentId, request);
    }

    @DeleteMapping("/comments/{commentId}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteComment(@PathVariable Long commentId, @RequestBody @Valid CommentRequest request) {
        service.deleteComment(commentId);
    }

}
