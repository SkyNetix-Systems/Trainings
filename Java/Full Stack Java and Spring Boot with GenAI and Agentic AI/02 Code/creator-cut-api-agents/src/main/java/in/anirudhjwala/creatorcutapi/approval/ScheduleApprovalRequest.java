package in.anirudhjwala.creatorcutapi.approval;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ScheduleApprovalRequest(
        @NotBlank @Pattern(regexp = "[a-z0-9-]{1,80}")
        String creatorId,

        @NotBlank @Pattern(regexp = "[a-z0-9-]{1,80}")
        String recordingId,

        @NotBlank @Size(max = 120)
        String contentTitle,

        @NotBlank @Pattern(regexp = "[a-z0-9-]{1,80}")
        String slotId
) {
}
