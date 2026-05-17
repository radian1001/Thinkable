package com.radian1001.projects.Lovable_clone.entity;

import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.FieldDefaults;

/**
 * Represents a subscription plan in the system.
 *
 * A Plan defines the limits, features, and billing configuration available to a user.
 * Each user is associated with a plan (e.g., FREE, PRO, ENTERPRISE),
 * which controls their usage of system resources such as:
 * - Number of projects
 * - AI token usage per day
 * - Preview/deployment limits
 * - Access to unlimited AI features
 *
 * This entity is also linked with external billing systems (e.g., Stripe)
 * using the stripePriceId to manage subscriptions and payments.
 *
 * The active flag determines whether the plan is currently available for users.
 *
 * TODO:
 * Add persistence annotations and normalize price/billing metadata when plan storage is finalized.
 */
@Getter
@Setter
@FieldDefaults(level= AccessLevel.PRIVATE)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Plan {

    // Unique identifier for each subscription plan
    private Long id;

    // Name of the plan (e.g., FREE, PRO, ENTERPRISE)
    private String name;

    // Stripe Price ID mapped to this plan (used for billing & subscription management)
    private String stripePriceId;

    // Maximum number of projects a user can create under this plan
    private Integer maxProjects;

    // Maximum number of AI tokens allowed per day
    // (Used to limit AI usage like code generation, prompts, etc.)
    private Integer maxTokensPerDay;

    // Maximum number of preview deployments (or live instances)
    // Represents how many times a user can run/preview their app
    private Integer maxPreviews;

    // Whether the plan provides unlimited AI usage
    // If true → ignore token limits
    private Boolean unlimitedAi;

    // Flag to indicate if the plan is currently active and available for users
    private Boolean active;
}
