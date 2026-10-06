package org.team.projectmanager.issue;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.util.List;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.team.projectmanager.issue.dto.IssueCreateRequest;
import org.team.projectmanager.issue.dto.IssueResponse;
import org.team.projectmanager.issue.dto.IssueUpdateRequest;
import org.team.projectmanager.common.PagedResponse;

@RestController
@RequestMapping("/api/v1")
class IssueController {

    private final IssueService service;

    IssueController(IssueService service) {
        this.service = service;
    }

    @ResponseStatus(value = HttpStatus.CREATED)
    @PostMapping("projects/{projectId}/tasks/{taskId}/issues")
    public IssueResponse createIssue(@PathVariable long projectId, @PathVariable long taskId, @RequestBody @Valid IssueCreateRequest request) {
        return service.openIssue(projectId,taskId, request);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @GetMapping("/projects/{projectId}/issues")
    public PagedResponse<IssueResponse> getProjectIssues(@PathVariable long projectId,
            @RequestParam(defaultValue = "0") @Min(0) int page, @RequestParam(defaultValue = "25") @Max(30) int size,
            @RequestParam(defaultValue = "ASC") Direction direction) {

        return PagedResponse.from(service.findProjectIssues(projectId,page,size,direction));
    }

    @ResponseStatus(value = HttpStatus.OK)
    @GetMapping("/tasks/{taskId}/issues")
    public PagedResponse<IssueResponse> getTaskIssues(@PathVariable long taskId,
            @RequestParam(defaultValue = "0") @Min(0) int page, @RequestParam(defaultValue = "15") @Max(30) int size,
            @RequestParam(defaultValue = "ASC") Direction direction) {

        return PagedResponse.from(service.findTaskIssues(taskId,page,size,direction));
    }

    @ResponseStatus(value = HttpStatus.OK)
    @GetMapping("/user/issues")
    public PagedResponse<IssueResponse> getTaskIssuesUser(
            @RequestParam(defaultValue = "0") @Min(0) int page, @RequestParam(defaultValue = "15") @Max(30) int size,
            @RequestParam(defaultValue = "ASC") Direction direction) {

        return PagedResponse.from(service.findIssuesByUser(page,size,direction));
    }

    @ResponseStatus(value = HttpStatus.OK)
    @GetMapping("/tasks/{taskId}/issues/close")
    public List<IssueResponse> getClosedIssues(@PathVariable long taskId) {
        return List.of();
    }

    @ResponseStatus(value = HttpStatus.OK)
    @GetMapping("/issues/{issueId}")
    public IssueResponse getIssue(@PathVariable long issueId) {
        return service.findIssue(issueId);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @PutMapping("/issues/{issueId}")
    public IssueResponse updateIssue(@PathVariable long issueId, @RequestBody @Valid IssueUpdateRequest request) {
        return service.updateIssueDetails(issueId, request);
    }

    @ResponseStatus(value = HttpStatus.OK)
    @PutMapping("/issues/{issueId}/close")
    public IssueResponse closeIssue(@PathVariable long issueId) {
        return service.closeIssue(issueId);
    }

}
