package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.subscription.CheckoutRequest;
import com.radian1001.projects.Lovable_clone.dto.subscription.CheckoutResponse;
import com.radian1001.projects.Lovable_clone.dto.subscription.PlanResponse;
import com.radian1001.projects.Lovable_clone.dto.subscription.PortalResponse;
import com.radian1001.projects.Lovable_clone.dto.subscription.SubscriptionResponse;
import com.radian1001.projects.Lovable_clone.service.SubscriptionService;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {

    @Override
    public SubscriptionResponse getCurrentSubscription(Long userId) {
        return new SubscriptionResponse(
                currentPlan(),
                "ACTIVE",
                Instant.now().plusSeconds(2592000),
                12000L
        );
    }

    @Override
    public CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId) {
        return new CheckoutResponse(
                "https://billing.example.com/checkout?userId=" + userId + "&planId=" + request.planId()
        );
    }

    @Override
    public PortalResponse openCustomerPortal(Long userId) {
        return new PortalResponse("https://billing.example.com/portal?userId=" + userId);
    }

    private PlanResponse currentPlan() {
        return new PlanResponse(2L, "Pro", 25, 100000, false, "$19/mo");
    }
}
