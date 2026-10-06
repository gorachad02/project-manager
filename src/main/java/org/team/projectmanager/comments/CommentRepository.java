package org.team.projectmanager.comments;

import java.util.List;
import java.util.Optional;
import org.springframework.data.repository.ListCrudRepository;
import org.team.projectmanager.common.vo.UserId;

interface CommentRepository extends ListCrudRepository<Comment, CommentId> {

    Optional<Comment> findByIdAndUserId(CommentId commentId, UserId userId);

    List<Comment> findByIssueId(Long issueId);
    List<Comment> findByUserId(UserId userId);
}
