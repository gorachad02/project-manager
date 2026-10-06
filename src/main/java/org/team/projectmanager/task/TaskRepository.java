package org.team.projectmanager.task;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.team.projectmanager.common.vo.UserId;

interface TaskRepository extends ListCrudRepository<Task, TaskId>, PagingAndSortingRepository<Task, TaskId> {

    @Modifying
    @Query("DELETE FROM task WHERE id = :id")
    int deleteTaskById(TaskId id);

    Optional<Task> findByIdAndCreatedBy(TaskId taskId, UserId createdBy);

    Page<Task> findByProjectId(Long projectId, Pageable pageable);
}
