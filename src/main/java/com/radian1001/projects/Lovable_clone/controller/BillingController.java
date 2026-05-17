package com.radian1001.projects.Lovable_clone.controller;


import com.radian1001.projects.Lovable_clone.dto.subscription.*;
import com.radian1001.projects.Lovable_clone.service.PlanService;
import com.radian1001.projects.Lovable_clone.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for billing and subscription endpoints.
 *
 * TODO:
 * Replace hardcoded user ids with the authenticated principal and add webhook-safe
 * billing state synchronization once payment integration is finalized.
 */
@RestController

public class BillingController {

    // Service used to fetch the subscription plans that can be shown to the client.
    private final PlanService planService;

    // Service used to read and manage the current user's subscription actions.
    private final SubscriptionService subscriptionService;

    public BillingController(PlanService planService, SubscriptionService subscriptionService) {
        this.planService = planService;
        this.subscriptionService = subscriptionService;
    }

    /**
     * Returns all active plans that can be purchased by a user.
     */
    @GetMapping("/api/plans")
    public ResponseEntity<List<PlanResponse>> getAllPlans() {
        return ResponseEntity.ok(planService.getAllActivePlans());
    }

    /**
     * Returns the current subscription state for the logged-in user.
     */
    @GetMapping("/api/me/subscription")
    public ResponseEntity<SubscriptionResponse> getMySubscription() {
        Long userId = 1L;
        return ResponseEntity.ok(subscriptionService.getCurrentSubscription(userId));
    }

    /**
     * Creates a checkout session for the selected plan.
     */
    @PostMapping("/api/stripe/checkout")
    public ResponseEntity<CheckoutResponse> createCheckoutResponse(
            @RequestBody CheckoutRequest request
    ) {
        Long userId = 1L;
        return ResponseEntity.ok(subscriptionService.createCheckoutSessionUrl(request, userId));
    }

    /**
     * Opens the billing portal for the current user.
     */
    @PostMapping("/api/stripe/portal")
    public ResponseEntity<PortalResponse> openCustomerPortal() {
        Long userId = 1L;
        return ResponseEntity.ok(subscriptionService.openCustomerPortal(userId));
    }
}
