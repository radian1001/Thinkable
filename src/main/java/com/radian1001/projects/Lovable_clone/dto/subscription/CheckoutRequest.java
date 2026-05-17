package com.radian1001.projects.Lovable_clone.dto.subscription;

/**
 * Request payload used to start a subscription checkout flow.
 *
 * @param planId identifier of the plan the user wants to purchase
 *
 * TODO:
 * Add coupon or billing-cycle options if checkout supports them later.
 */
public record CheckoutRequest(
        Long planId
) {
}
