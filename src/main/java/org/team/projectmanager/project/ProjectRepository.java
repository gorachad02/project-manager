package org.team.projectmanager.project;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

interface ProjectRepository extends ListCrudRepository<Project, ProjectId>, PagingAndSortingRepository<Project, ProjectId> {

    @Query(value = """
           SELECT id, title, description, created_by, created_at, updated_at, version,
           word_similarity(:term, LOWER(title)) AS similarity_score
           FROM projects
           WHERE word_similarity(:term, LOWER(title)) >= :threshold
           ORDER BY similarity_score DESC, id ASC
           LIMIT :limit OFFSET :offset
           """)
    List<Project> searchByTitle(@Param("term") ProjectTitle title, @Param("threshold") double threshold,
            @Param("limit") int limit, @Param("offset") long offset);
}
