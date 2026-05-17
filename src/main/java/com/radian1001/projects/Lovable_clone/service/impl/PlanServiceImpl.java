package com.radian1001.projects.Lovable_clone.service.impl;

import com.radian1001.projects.Lovable_clone.dto.subscription.PlanResponse;
import com.radian1001.projects.Lovable_clone.service.PlanService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanServiceImpl implements PlanService {

    @Override
    public List<PlanResponse> getAllActivePlans() {
        return List.of(
                new PlanResponse(1L, "Free", 2, 10000, false, "$0/mo"),
                new PlanResponse(2L, "Pro", 25, 100000, false, "$19/mo"),
                new PlanResponse(3L, "Enterprise", null, null, true, "Contact sales")
        );
    }
}
