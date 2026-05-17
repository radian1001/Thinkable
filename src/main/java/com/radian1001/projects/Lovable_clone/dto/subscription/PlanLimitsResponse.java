package com.radian1001.projects.Lovable_clone.dto.subscription;

/**
 * Subscription limit payload used by the usage screen.
 *
 * @param planName name of the currently active plan
 * @param maxTokensPerDay token limit enforced each day for the current plan
 * @param maxProjects project-creation limit available under the plan
 * @param unlimitedAi flag that tells the client whether AI limits should be treated as unlimited
 *
 * TODO:
 * Add preview and storage limits if the dashboard starts showing them.
 */
public record PlanLimitsResponse(
        String planName,
        int maxTokensPerDay,
        int maxProjects,
        boolean unlimitedAi
) {
}
