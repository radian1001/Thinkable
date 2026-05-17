package com.radian1001.projects.Lovable_clone.dto.subscription;

import java.time.Instant;

/**
 * Current subscription snapshot returned to the client.
 *
 * @param plan plan details currently assigned to the user
 * @param status current subscription state used by the UI to show billing status
 * @param periodEnd end of the active billing period
 * @param tokensUsedThisCycle token usage accumulated in the current billing cycle
 *
 * TODO:
 * Add cancellation flags if the frontend needs renewal state visibility.
 */
public record SubscriptionResponse(
        PlanResponse plan,
        String status,
        Instant periodEnd,
        Long tokensUsedThisCycle
) {
}
