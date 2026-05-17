package com.radian1001.projects.Lovable_clone.dto.subscription;

/**
 * Response containing the external checkout URL.
 *
 * @param checkoutUrl provider URL the client should open to continue payment
 *
 * TODO:
 * Include a session id if the frontend needs to poll checkout status directly.
 */
public record CheckoutResponse(String checkoutUrl) {
}
