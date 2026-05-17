package com.radian1001.projects.Lovable_clone.entity;

import com.radian1001.projects.Lovable_clone.enums.SubscriptionStatus;
import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

/**
 * Represents a user's subscription in the system.
 *
 * This entity acts as a bridge between a User and a Plan, storing
 * all billing-related and lifecycle information of the subscription.
 *
 * It tracks:
 * - Which user is subscribed
 * - Which plan they are using
 * - Stripe billing identifiers
 * - Subscription period (start & end)
 * - Cancellation behavior
 *
 * Unlike Plan (which is static), Subscription is dynamic and changes
 * over time based on upgrades, renewals, or cancellations.
 *
 * TODO:
 * Fix naming inconsistencies and add entity mappings before this model is persisted.
 */
@Getter
@Setter
@FieldDefaults(level= AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Subscription {

    // Unique identifier for each subscription
    Long id;

    // The user who owns this subscription
    // Represents "who is subscribed"
    User user;

    SubscriptionStatus status;

    // The plan associated with this subscription (FREE, PRO, etc.)
    // Represents "what features the user gets"
    Plan plan;

    // Stripe Customer ID (used to identify the user in Stripe system)
    // Example: cus_abc123
    String stripeCustomerId;

    // Stripe Subscription ID (used to manage billing lifecycle in Stripe)
    // Example: sub_xyz456
    String stripeSubscriptionId;

    // Start of the current billing period
    // Example: 1 April 2026
    Instant currentPeriodStart;

    // End of the current billing period
    // Example: 1 May 2026
    // ⚠️ NOTE: Rename this to `currentPeriodEnd` (typo fix)
    Instant getCurrentPeriodEnd;

    // Indicates whether the subscription will be cancelled at the end of current period
    // true  → Will NOT renew (user cancelled)
    // false → Will auto-renew
    Boolean cancelAtPeriodEnd;

    // Timestamp when the subscription was created
    Instant createdAt;

    // Timestamp when the subscription was last updated
    // (e.g., plan change, renewal, cancellation)
    Instant updatedAt;

}
