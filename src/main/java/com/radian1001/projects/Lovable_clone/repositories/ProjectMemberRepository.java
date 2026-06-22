package com.radian1001.projects.Lovable_clone.repositories;

import com.radian1001.projects.Lovable_clone.entity.ProjectMember;
import com.radian1001.projects.Lovable_clone.entity.ProjectMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, ProjectMemberId> {

    //JPQL query to find all project members by project id, also we are using the ProjectMemberId as the primary key of the ProjectMember entity, so we need to use the ProjectMemberId.projectId to find the project members by project id.
    List<ProjectMember> findByIdProjectId(Long projectId);
}
