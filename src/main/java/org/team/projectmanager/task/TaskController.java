package org.team.projectmanager.task;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.team.projectmanager.common.PagedResponse;
import org.team.projectmanager.task.dto.CreateTaskRequest;
import org.team.projectmanager.task.dto.TaskResponse;
import org.team.projectmanager.task.dto.TaskUpdateRequest;

@RestController
@RequestMapping("/api/v1")
class TaskController {

    private final TaskService taskService;

    TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/projects/{projectId}/tasks")
    @ResponseStatus(value = HttpStatus.OK)
    public PagedResponse<TaskResponse> getTaskList(@PathVariable long projectId,
            @RequestParam(defaultValue = "0") @Min(0) int page, @RequestParam(defaultValue = "15") @Max(30) int size,
            @RequestParam(defaultValue = "ASC") Direction direction) {

        return PagedResponse.from(taskService.getTasksForProject(projectId, page, size, direction));
    }

    @PreAuthorize("hasAuthority('ROLE_MANAGER')")
    @PostMapping("/projects/{projectId}/tasks")
    @ResponseStatus(code = HttpStatus.CREATED)
    public TaskResponse saveTask(@PathVariable long projectId, @RequestBody @Valid CreateTaskRequest createTaskRequest) {
        return taskService.createTask(projectId, createTaskRequest);
    }

    @GetMapping("/tasks/{taskId}")
    @ResponseStatus(value = HttpStatus.OK)
    public TaskResponse getTask(@PathVariable long taskId) {
        return taskService.getTask(taskId);
    }

    @PreAuthorize("hasAuthority('ROLE_MANAGER')")
    @PutMapping("/tasks/{taskId}")
    @ResponseStatus(code = HttpStatus.OK)
    public TaskResponse updateTask(@PathVariable long taskId, @RequestBody @Valid TaskUpdateRequest request) {
        return taskService.updateTaskDetails(request, taskId);
    }

    @PreAuthorize("hasAuthority('ROLE_MANAGER')")
    @PutMapping("/tasks/{taskId}/close")
    @ResponseStatus(value = HttpStatus.OK)
    public TaskResponse closeTask(@PathVariable long taskId) {
        return taskService.completeTask(taskId);
    }

    @PreAuthorize("hasAuthority('ROLE_MANAGER')")
    @DeleteMapping("/tasks/{taskId}")
    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable long taskId) {
        taskService.deleteTask(taskId);
    }

}
