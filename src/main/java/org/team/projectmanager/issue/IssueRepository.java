package org.team.projectmanager.issue;

import java.util.Optional;
import org.apache.catalina.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.team.projectmanager.common.vo.UserId;

interface IssueRepository extends ListCrudRepository<Issue, IssueId>, PagingAndSortingRepository<Issue, IssueId> {

    @Modifying
    @Query("DELETE FROM issue WHERE id = :id")
    int deleteIssueById(IssueId id);

    Optional<Issue> findByIdAndIssuedBy(IssueId issueId, UserId issuedBy);
    Page<Issue> findByIssuedBy(UserId issuedBy, Pageable pageable);
    Page<Issue> findByTaskId(Long taskId, Pageable pageable);
    Page<Issue> findByProjectId(Long projectId, Pageable pageable);
}
