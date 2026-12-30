package in.anirudhjwala.creatorcutapi.approval;

public record ScheduleApproval(
        String id,
        String creatorId,
        String recordingId,
        String contentTitle,
        String slotId,
        ApprovalStatus status,
        String reviewedBy
) {
}
