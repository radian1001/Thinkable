package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.subscription.PlanLimitsResponse;
import com.radian1001.projects.Lovable_clone.dto.subscription.UsageTodayResponse;
import com.radian1001.projects.Lovable_clone.service.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {

    @Override
    public UsageTodayResponse getTodayUsageOfUser(Long userId) {
        return new UsageTodayResponse(1200, 100000, 1, 3);
    }

    @Override
    public PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId) {
        return new PlanLimitsResponse("Pro", 100000, 25, false);
    }
}
