package com.radian1001.projects.Lovable_clone.dto.subscription;

/**
 * Response containing the customer billing portal URL.
 *
 * @param portalUrl provider URL that lets the user manage billing details
 *
 * TODO:
 * Add expiration or fallback metadata if the billing provider requires it.
 */
public record PortalResponse(String portalUrl) {
}
