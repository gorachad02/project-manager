package org.team.projectmanager.task;

import static org.team.projectmanager.task.TaskNotFoundException.notFoundException;

import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.team.projectmanager.common.UserContext;
import org.team.projectmanager.common.vo.UserId;
import org.team.projectmanager.task.dto.CreateTaskRequest;
import org.team.projectmanager.task.dto.TaskResponse;
import org.team.projectmanager.task.dto.TaskUpdateRequest;

@Service
class TaskService {

    private final TaskRepository repository;
    private final UserContext userContext;

    TaskService(TaskRepository repository, UserContext userContext) {
        this.repository = repository;
        this.userContext = userContext;
    }

    private static String fromAssignees(UserId userId) {
        return userId.value();
    }

    TaskResponse createTask(Long projectId, CreateTaskRequest request) {

        var newTask = Task.create(new TaskTitle(request.title()),
                                  projectId,
                                  request.description(),
                                  request.taskGroup(),
                                  new UserId(userContext.getCurrentUserEmail()),
                                  request.assignees().stream().map(UserId::new).collect(Collectors.toUnmodifiableSet())
        );
        return toTaskResponse(repository.save(newTask));
    }


    TaskResponse getTask(Long taskId) {
        return repository.findById(new TaskId(taskId)).map(TaskService::toTaskResponse)
                         .orElseThrow(() -> notFoundException(taskId));
    }

    Page<TaskResponse> getTasksForProject(Long projectId, Integer page, Integer size, Direction direction) {
        var pageable = PageRequest.of(page,size,direction, "createdAt");
        return repository.findByProjectId(projectId, pageable).map(TaskService::toTaskResponse);
    }

    TaskResponse updateTaskDetails(TaskUpdateRequest request, Long taskId) {

        var storedTask = repository.findById(new TaskId(taskId)).orElseThrow(() -> notFoundException(taskId));

        storedTask.updateDetails(
                request.title() == null ? storedTask.getTitle() : new TaskTitle(request.title()),
                request.description() == null ? storedTask.getDescription() : request.description(),
                request.taskGroup() == null ? storedTask.getTaskGroup() : request.taskGroup()
        );

        storedTask.updateProgress(
                request.progress() != null ? TaskProgress.valueOf(request.progress()) : storedTask.getProgress()
        );

        if (request.assignees() != null)
            storedTask.updateAssignees(request.assignees().stream()
                                              .map(UserId::new)
                                              .collect(Collectors.toUnmodifiableSet()));

        return toTaskResponse(repository.save(storedTask));
    }

    TaskResponse completeTask(Long taskId) {
        var storedTask = repository.findById(new TaskId(taskId)).orElseThrow(() -> notFoundException(taskId));
        storedTask.markAsComplete();
        return toTaskResponse(repository.save(storedTask));
    }

    void deleteTask(Long taskId) {
        int affectedRow = repository.deleteTaskById(new TaskId(taskId));
        if (affectedRow == 0)
            throw notFoundException(taskId);
    }

    private static TaskResponse toTaskResponse(Task task) {
        return new TaskResponse(task.getId().value(),
                                task.getTitle().value(),
                                task.getDescription(), task.getProjectId(),
                                task.getTaskGroup(),
                                task.getCreatedBy().value(),
                                task.getAssignees().stream().
                                    map(TaskService::fromAssignees).collect(Collectors.toUnmodifiableSet()),
                                task.getCreatedAt(),
                                task.getProgress().name());
    }
}