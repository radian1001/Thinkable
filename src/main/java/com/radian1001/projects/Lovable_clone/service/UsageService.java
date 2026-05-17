package com.radian1001.projects.Lovable_clone.service;


import com.radian1001.projects.Lovable_clone.dto.subscription.PlanLimitsResponse;
import com.radian1001.projects.Lovable_clone.dto.subscription.UsageTodayResponse;

/**
 * Service contract for usage and limit reporting.
 *
 * TODO:
 * Add an implementation that aggregates usage logs and plan limits accurately by day.
 */
public interface UsageService {
     /**
      * Returns today's usage totals for the given user.
      */
     UsageTodayResponse getTodayUsageOfUser(Long userId);

    /**
     * Returns the current subscription limits for the given user.
     */
    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
