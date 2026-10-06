package org.team.projectmanager.comments;

import static org.team.projectmanager.comments.CommentNotFoundException.notFoundException;


import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.team.projectmanager.comments.dto.CommentRequest;
import org.team.projectmanager.comments.dto.CommentResponse;
import org.team.projectmanager.common.UserContext;
import org.team.projectmanager.common.vo.UserId;

@Service
class CommentService {

    private final CommentRepository repository;
    private final UserContext userContext;

    CommentService(CommentRepository repository, UserContext userContext) {
        this.repository = repository;
        this.userContext = userContext;
    }

    private static CommentResponse toCommentResponse(Comment comment) {
        return new CommentResponse(comment.getId().value(),
                                   comment.getUserId().value(),
                                   comment.getMessage(),
                                   comment.getTaggedUsers().stream().map(UserId::value).collect(
                                           Collectors.toUnmodifiableSet()),
                                   comment.getCreatedAt());
    }

    private Set<UserId> toUserIdSet( @Nullable Set<String> users) {
        return users == null ? Set.of() : users.stream().map(UserId::new).collect(Collectors.toUnmodifiableSet());
    }

    public CommentResponse writeComment(Long issueId, CommentRequest request) {
        var newComment = Comment.writeComment(issueId,
                                              new UserId(userContext.getCurrentUserEmail()),
                                              request.message(),
                                              toUserIdSet(request.taggedUsers()));

        return toCommentResponse(repository.save(newComment));
    }

    public CommentResponse openComment(Long commentId) {
        return repository.findById(new CommentId(commentId))
                         .map(CommentService::toCommentResponse)
                         .orElseThrow(() -> notFoundException(commentId));
    }

    public List<CommentResponse> getComments(Long issueId){
        return repository.findByIssueId(issueId).stream().map(CommentService::toCommentResponse).toList();
    }

    public CommentResponse updateComment(Long commentId, CommentRequest request){
        var savedComment = repository.findByIdAndUserId(new CommentId(commentId),new UserId(userContext.getCurrentUserEmail()))
                                     .orElseThrow(() -> notFoundException(commentId));

        savedComment.updateComment(request.message(), toUserIdSet(request.taggedUsers()));

        return toCommentResponse(repository.save(savedComment));
    }

    public void deleteComment(Long commentId){
        repository.deleteById(new CommentId(commentId));
    }

}
