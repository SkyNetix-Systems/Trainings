package in.anirudhjwala.creatorcutapi.approval;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record ScheduleApprovalReviewRequest(
        @NotNull ReviewerDecision decision,
        @NotBlank @Pattern(regexp = "[a-z0-9-]{1,80}")
        String reviewerId
) {
}
