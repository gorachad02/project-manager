package org.team.projectmanager.project;

import static org.team.projectmanager.project.ProjectNotFoundException.notFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import org.team.projectmanager.common.UserContext;
import org.team.projectmanager.common.vo.UserId;
import org.team.projectmanager.project.dto.CreateProjectRequest;
import org.team.projectmanager.project.dto.ProjectResponse;
import org.team.projectmanager.project.dto.ProjectUpdateRequest;

@Service
class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserContext userContext;
    private static final double SEARCH_OFFSET = 0.5;

    ProjectService(ProjectRepository projectRepository, UserContext userContext) {
        this.projectRepository = projectRepository;
        this.userContext = userContext;
    }

    ProjectResponse findProject(Long projectId) {
        return projectRepository.findById(new ProjectId(projectId))
                                .map(this::toProjectResponse)
                                .orElseThrow(() -> notFoundException(projectId));
    }

    Page<ProjectResponse> searchProjects(String search, Integer page, Integer size) {
        var pageable = PageRequest.of(page, size);

        var searchResult = projectRepository.searchByTitle(new ProjectTitle(search), SEARCH_OFFSET, size, pageable.getOffset())
                                            .stream()
                                            .map(this::toProjectResponse)
                                            .toList();

        return new PageImpl<>(searchResult, pageable, searchResult.size());
    }

    Page<ProjectResponse> getProjects( Integer page, Integer size, Direction direction){
        var pageable = PageRequest.of(page,size,direction,"createdAt");
        return projectRepository.findAll(pageable).map(this::toProjectResponse);
    }

    ProjectResponse saveProject(CreateProjectRequest request) {
        var savedProject = projectRepository.save(Project.create(new ProjectTitle(request.name()),
                                                                 request.description(),
                                                                 new UserId(userContext.getCurrentUserEmail())));
        return toProjectResponse(savedProject);
    }

    ProjectResponse updateProject(ProjectUpdateRequest request, Long projectId) {
        var savedProject = projectRepository.findById(new ProjectId(projectId)).orElseThrow(() -> notFoundException(projectId));
        savedProject.update(request.name() != null ? new ProjectTitle(request.name()) : savedProject.getTitle(),
                            request.description() != null ? request.description() : savedProject.getDescription());
        return toProjectResponse(projectRepository.save(savedProject));
    }

    private ProjectResponse toProjectResponse(Project project) {
        return new ProjectResponse(project.getId().value(),
                                   project.getTitle().value(),
                                   project.getDescription(),
                                   (userContext.isManager() ? project.getCreatedBy().value() : ""),
                                   project.getCreatedAt(),
                                   project.getUpdatedAt());
    }
}
