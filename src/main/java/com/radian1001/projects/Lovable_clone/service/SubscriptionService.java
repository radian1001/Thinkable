package com.radian1001.projects.Lovable_clone.service;


import com.radian1001.projects.Lovable_clone.dto.subscription.CheckoutRequest;
import com.radian1001.projects.Lovable_clone.dto.subscription.CheckoutResponse;
import com.radian1001.projects.Lovable_clone.dto.subscription.PortalResponse;
import com.radian1001.projects.Lovable_clone.dto.subscription.SubscriptionResponse;

/**
 * Service contract for subscription lifecycle actions.
 *
 * TODO:
 * Add an implementation backed by the billing provider and local subscription storage.
 */
public interface SubscriptionService {
    /**
     * Returns the current subscription for the given user.
     */
    SubscriptionResponse getCurrentSubscription(Long userId);

    /**
     * Creates a checkout session URL for the selected plan and user.
     */
    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    /**
     * Opens the customer billing portal for the given user.
     */
    PortalResponse openCustomerPortal(Long userId);
}
