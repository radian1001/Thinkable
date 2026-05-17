package com.radian1001.projects.Lovable_clone.service;



import com.radian1001.projects.Lovable_clone.dto.subscription.PlanResponse;

import java.util.List;

/**
 * Service contract for reading subscription plans.
 *
 * TODO:
 * Add an implementation that reads active plans from persistence or billing configuration.
 */
public interface PlanService {
     /**
      * Returns the plans that are currently available for purchase.
      */
     List<PlanResponse> getAllActivePlans();
}
