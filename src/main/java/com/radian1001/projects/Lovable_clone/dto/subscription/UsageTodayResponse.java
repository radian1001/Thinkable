package com.radian1001.projects.Lovable_clone.dto.subscription;

/**
 * Usage counters for the current day.
 *
 * @param tokensUsed number of AI tokens consumed today by the user
 * @param tokensLimit daily token limit allowed by the current plan
 * @param previewsRunning number of preview environments currently active
 * @param previewsLimit maximum preview environments allowed by the plan
 *
 * TODO:
 * Add reset time metadata if the UI needs to show when counters refresh.
 */
public record UsageTodayResponse(
        Integer tokensUsed,
        Integer tokensLimit,
        Integer previewsRunning,
        Integer previewsLimit
) {
}
