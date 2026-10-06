package org.team.projectmanager.project;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.team.projectmanager.project.dto.CreateProjectRequest;
import org.team.projectmanager.project.dto.ProjectResponse;
import org.team.projectmanager.project.dto.ProjectUpdateRequest;
import org.team.projectmanager.common.PagedResponse;

@RestController
@RequestMapping("/api/v1/projects")
class ProjectController {

    private final ProjectService service;

    ProjectController(ProjectService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public ProjectResponse getProject(@PathVariable long id) {
        return service.findProject(id);
    }

    @GetMapping("/search")
    @ResponseStatus(code = HttpStatus.OK)
    public PagedResponse<ProjectResponse> searchProjects(
            @RequestParam(name = "q", defaultValue = "") String searchTitle,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "15") @Max(30) int size) {

        return PagedResponse.from(service.searchProjects(searchTitle, page, size));
    }

    @GetMapping
    @ResponseStatus(code = HttpStatus.OK)
    public PagedResponse<ProjectResponse> getProjects(@RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "15") @Max(30) @Max(30) int size, @RequestParam(defaultValue = "ASC") Direction direction) {

        return PagedResponse.from(service.getProjects(page, size, direction));
    }

    @PreAuthorize("hasAuthority('ROLE_MANAGER')")
    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public ProjectResponse createProject(@RequestBody @Valid CreateProjectRequest projectRequest) {
        return service.saveProject(projectRequest);
    }

    @PreAuthorize("hasAuthority('ROLE_MANAGER')")
    @PutMapping("/{id}")
    @ResponseStatus(code = HttpStatus.OK)
    public ProjectResponse updateProject(@RequestBody @Valid ProjectUpdateRequest projectRequest, @PathVariable long id) {
        return service.updateProject(projectRequest, id);
    }

}
