package com.radian1001.projects.Lovable_clone.mapper;

import com.radian1001.projects.Lovable_clone.dto.member.MemberResponse;
import com.radian1001.projects.Lovable_clone.entity.Project;
import com.radian1001.projects.Lovable_clone.entity.ProjectMember;
import com.radian1001.projects.Lovable_clone.entity.User;
import jakarta.persistence.Table;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMemberMapper {
    
    // An owner is a user, but MemberResponse needs projectRole and invitedAt.
    // We map projectRole to EDITOR for the owner, and ignore invitedAt.
//    @org.mapstruct.Mapping(target = "projectRole", constant = "EDITOR")
//    @org.mapstruct.Mapping(target = "invitedAt", ignore = true)
    MemberResponse toProjectMemberResponseFromOwner(User owner);

//    // A ProjectMember has a nested User object. We tell MapStruct to extract
//    // the user details (id, name, avatarUrl, email) from the nested 'user' field.
//    @org.mapstruct.Mapping(source = "user.id", target = "id")
//    @org.mapstruct.Mapping(source = "user.name", target = "name")
//    @org.mapstruct.Mapping(source = "user.email", target = "email")
//    @org.mapstruct.Mapping(source = "user.avatarUrl", target = "avatarUrl")
    MemberResponse toMemberResponseFromProjectMember(ProjectMember projectMember);
}

