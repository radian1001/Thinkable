package com.radian1001.projects.Lovable_clone.mapper;

import com.radian1001.projects.Lovable_clone.dto.project.ProjectResponse;
import com.radian1001.projects.Lovable_clone.dto.project.ProjectSummaryRecord;
import com.radian1001.projects.Lovable_clone.entity.Project;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);
    ProjectSummaryRecord toProjectSummaryRecord(Project project);
    List<ProjectSummaryRecord> toListProjectSummaryRecord(List<Project> projects);
}
