package com.radian1001.projects.Lovable_clone.dto.subscription;

/**
 * Public plan payload returned by the billing APIs.
 *
 * @param id unique plan id used to start checkout for the selected plan
 * @param name display name of the plan shown in the pricing UI
 * @param maxProjects project count limit included in the plan
 * @param maxTokensPerDay daily AI token limit for the plan
 * @param unlimitedAi flag indicating whether AI usage should bypass token caps
 * @param price human-readable or formatted price shown to the user
 *
 * TODO:
 * Consider separating display price from raw billing metadata if both are needed.
 */
public record PlanResponse(
        Long id,
        String name,
        Integer maxProjects,
        Integer maxTokensPerDay,
        Boolean unlimitedAi,
        String price
) {
}
