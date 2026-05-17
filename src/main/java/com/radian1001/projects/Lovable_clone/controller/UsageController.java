package com.radian1001.projects.Lovable_clone.controller;


import com.radian1001.projects.Lovable_clone.dto.subscription.PlanLimitsResponse;
import com.radian1001.projects.Lovable_clone.dto.subscription.UsageTodayResponse;
import com.radian1001.projects.Lovable_clone.service.UsageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for usage and plan-limit endpoints.
 *
 * TODO:
 * Replace hardcoded user ids with authenticated context and add caching if these
 * endpoints are called frequently by the dashboard.
 */
@RestController
@RequestMapping("/api/usage")
public class UsageController {

    // Service used to read token usage and subscription limits for the current user.
    private final UsageService usageService;

    public UsageController(UsageService usageService) {
        this.usageService = usageService;
    }

    /**
     * Returns today's usage counters for the current user.
     */
    @GetMapping("/today")
    public ResponseEntity<UsageTodayResponse> getTodayUsage() {
        Long userId = 1L;
        return ResponseEntity.ok(usageService.getTodayUsageOfUser(userId));
    }

    /**
     * Returns the active plan limits for the current user.
     */
    @GetMapping("/limits")
    public ResponseEntity<PlanLimitsResponse> getPlanLimits() {
        Long userId = 1L;
        return ResponseEntity.ok(usageService.getCurrentSubscriptionLimitsOfUser(userId));
    }
}
