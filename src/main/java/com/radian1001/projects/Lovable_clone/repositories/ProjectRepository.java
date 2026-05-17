package com.radian1001.projects.Lovable_clone.repositories;

import com.radian1001.projects.Lovable_clone.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository contract for persisting and reading {@link Project} data.
 *
 * Why this class exists:
 * Extending {@link JpaRepository} provides standard CRUD support without
 * writing manual DAO boilerplate.
 *
 * Where it is used:
 * Intended for injection into the future {@code ProjectService} implementation.
 *
 * TODO:
 * Add finder methods for owner, membership, and soft-delete aware queries.
 */

@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {

    @Query("SELECT p FROM Project p WHERE p.deletedAt IS NULL AND p.owner.id = :userId ORDER BY p.updatedAt DESC")
    List<Project> findByAccessibleByUserId(@Param("userId") Long userId);

    /**
     * Derived query to find a project by its id and the owner's id.
     *
     * Notes:
     * - Method name must refer to entity properties: Project has fields `id` and `owner`.
     * - To match nested property `owner.id` use `OwnerId` in the method name.
     * - Return Optional to express potential absence.
     */
    Optional<Project> findByIdAndOwnerId(Long id, Long ownerId);

    /**
     * Convenience: same as above but only returns a project that is not soft-deleted.
     */
    Optional<Project> findByIdAndOwnerIdAndDeletedAtIsNull(Long id, Long ownerId);
}
