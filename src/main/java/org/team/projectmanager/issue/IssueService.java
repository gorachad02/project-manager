package org.team.projectmanager.issue;

import static org.team.projectmanager.issue.IssueNotFoundException.notFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.team.projectmanager.common.UserContext;
import org.team.projectmanager.common.vo.UserId;
import org.team.projectmanager.issue.dto.IssueCreateRequest;
import org.team.projectmanager.issue.dto.IssueResponse;
import org.team.projectmanager.issue.dto.IssueUpdateRequest;

@Service
class IssueService {

    private final IssueRepository repository;
    private final UserContext userContext;

    IssueService(IssueRepository repository, UserContext userContext) {
        this.repository = repository;
        this.userContext = userContext;
    }

    public IssueResponse findIssue(Long issueId) {
        return repository.findById(new IssueId(issueId))
                         .map(IssueService::toIssueResponse)
                         .orElseThrow(() -> notFoundException(issueId));
    }

    public IssueResponse updateIssueDetails(Long issueId, IssueUpdateRequest request) {

        Issue storedIssue;

        if (userContext.isManager())
            storedIssue = repository.findById(new IssueId(issueId)).orElseThrow(() -> notFoundException(issueId));
        else
            storedIssue = repository.findByIdAndIssuedBy(new IssueId(issueId), new UserId(userContext.getCurrentUserEmail()))
                                    .orElseThrow(() -> notFoundException(issueId));

        storedIssue.updateDetails(
                request.newTitle() == null ? storedIssue.getTitle() : new IssueTitle(request.newTitle()),
                request.issueType() == null ? storedIssue.getType() : request.issueType(),
                request.description() == null ? storedIssue.getDescription() : request.description(),
                request.priority() == null ? storedIssue.getPriority() : request.priority()
        );

        return toIssueResponse(repository.save(storedIssue));
    }

    public IssueResponse closeIssue(Long issueId) {
        var savedIssue = repository.findById(new IssueId(issueId)).orElseThrow(() -> notFoundException(issueId));
        savedIssue.closeIssue();
        return toIssueResponse(repository.save(savedIssue));
    }

    public Page<IssueResponse> findProjectIssues(Long projectId, Integer page, Integer size, Direction direction) {
        var pageable = PageRequest.of(page, size, direction, "createdAt");
        return repository.findByProjectId(projectId, pageable).map(IssueService::toIssueResponse);
    }

    public Page<IssueResponse> findIssuesByUser( Integer page, Integer size, Direction direction){
        var pageable = PageRequest.of(page, size, direction, "createdAt");
        UserId user = new UserId(userContext.getCurrentUserEmail());
        return repository.findByIssuedBy(user, pageable).map(IssueService::toIssueResponse);
    }

    public Page<IssueResponse> findTaskIssues(Long taskId, Integer page, Integer size, Direction direction) {
        var pageable = PageRequest.of(page, size, direction, "createdAt");
        return repository.findByTaskId(taskId, pageable).map(IssueService::toIssueResponse);
    }

    private static IssueResponse toIssueResponse(Issue issue) {
        return new IssueResponse(issue.getId().value(),
                                 issue.getProjectId(),
                                 issue.getCreatedAt(),
                                 issue.getIssuedBy().value(),
                                 issue.getType(),
                                 issue.getDescription(),
                                 issue.getStatus(),
                                 issue.getPriority());
    }

    public IssueResponse openIssue(Long projectId, Long taskId, IssueCreateRequest request) {

        var issue = Issue.create(projectId,
                                 taskId,
                                 new UserId(userContext.getCurrentUserEmail()),
                                 request.type(),
                                 new IssueTitle(request.title()),
                                 request.description(),
                                 request.priority());

        return toIssueResponse(repository.save(issue));
    }

}
