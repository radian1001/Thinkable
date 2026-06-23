package com.radian1001.projects.Lovable_clone.controller;

import com.radian1001.projects.Lovable_clone.dto.member.InviteMemberRequest;
import com.radian1001.projects.Lovable_clone.dto.member.MemberResponse;
import com.radian1001.projects.Lovable_clone.dto.member.UpdateMemberRequest;
import com.radian1001.projects.Lovable_clone.repositories.ProjectMemberRepository;
import com.radian1001.projects.Lovable_clone.service.ProjectMemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for project membership management.
 *
 * TODO:
 * Replace hardcoded user ids with authenticated context and align the route name
 * with the final API contract if members become a nested resource.
 */
@RestController
@RequestMapping("/api/projects/{projectId}/member")
@RequiredArgsConstructor
public class ProjectMemberController {
    // Service used to list, invite, update, and remove members from a project.
    private final ProjectMemberService projectMemberService;

    /**
     * Returns all members assigned to one project.
     */
    @GetMapping
    public ResponseEntity<List<MemberResponse>>getProjectMembers(@PathVariable Long projectId ){
        Long userId=1L;
        return ResponseEntity.ok(projectMemberService.getProjectMembers(projectId,userId));
    }

    /**
     * Invites a new member into the given project.
     */
    @PostMapping
    public ResponseEntity<MemberResponse>inviteMember(
            @PathVariable Long projectId,
            @RequestBody  @Valid InviteMemberRequest inviteMemberRequest
    ){
        Long userId=1L;
        return ResponseEntity.status(HttpStatus.CREATED).body(projectMemberService.inviteMember(projectId,inviteMemberRequest,userId));

    }

    /**
     * Updates the role of an existing project member.
     */
    @PatchMapping("/{memberId}")
    public ResponseEntity<MemberResponse> updateMemberRole(
            @PathVariable Long memberId,
            @PathVariable Long projectId,
            @RequestBody @Valid UpdateMemberRequest updateMemberRequest
    ){
        Long userId=1L;
        return ResponseEntity.ok(projectMemberService.updateMemberRequest(memberId,projectId,updateMemberRequest,userId));
    }

    /**
     * Removes a member from the given project.
     */
    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> deleteMemberRole(
            @PathVariable Long projectId,
            @PathVariable Long memberId
    ) {
        Long userId = 1L;
        projectMemberService.deleteProjectMember(projectId, memberId, userId);
        return ResponseEntity.noContent().build();
    }
}
