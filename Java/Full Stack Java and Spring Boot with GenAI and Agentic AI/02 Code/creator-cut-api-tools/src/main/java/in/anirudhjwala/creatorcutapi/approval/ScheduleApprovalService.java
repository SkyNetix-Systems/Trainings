package in.anirudhjwala.creatorcutapi.approval;

import in.anirudhjwala.creatorcutapi.workspace.service.CreatorWorkspaceService;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class ScheduleApprovalService {
    private final CreatorWorkspaceService workspaceService;
    private final Map<String, ScheduleApproval> approvals = new HashMap<>();

    public ScheduleApprovalService(CreatorWorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    // util
    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is null or blank");
        }

        return value.strip();
    }

    public ScheduleApproval find(String approvalId) {
        var approval = approvals.get(approvalId);

        if (approval == null) {
            throw new IllegalArgumentException(approvalId + " does not exist");
        }

        return approval;
    }

    // request, review
    public ScheduleApproval request(
            String creatorId,
            String recordingId,
            String contentTitle,
            String slotId
    ) {
        workspaceService.creator(creatorId);
        workspaceService.recording(recordingId);
        workspaceService.requireSlot(creatorId, slotId);

        var normalizedText = requireText(contentTitle, "Content title");
        var requestKey = String.join("|", creatorId, recordingId, contentTitle, slotId);

        var requestId = UUID.nameUUIDFromBytes(requestKey.getBytes(
                StandardCharsets.UTF_8
        )).toString();

        return approvals.computeIfAbsent(requestId, ignored -> new ScheduleApproval(
                requestId,
                creatorId,
                recordingId,
                normalizedText,
                slotId,
                ApprovalStatus.PENDING_CREATOR_REVIEW,
                null
        ));
    }

    public ScheduleApproval review(
            String approvalId,
            ReviewerDecision decision,
            String reviewerId
    ) {
        var current = find(approvalId);
        var reviewer = requireText(reviewerId, "Reviewer ID");
        var targetStatus = switch (decision) {
            case APPROVE -> ApprovalStatus.APPROVED;
            case REJECT -> ApprovalStatus.REJECTED;
        };

        if (current.status() == targetStatus) {
            return current;
        }

        if (current.status() != ApprovalStatus.PENDING_CREATOR_REVIEW) {
            throw new IllegalArgumentException(
                    approvalId + " is already completed"
            );
        }

        var reviewed = new ScheduleApproval(
                current.id(),
                current.creatorId(),
                current.recordingId(),
                current.contentTitle(),
                current.slotId(),
                targetStatus,
                reviewer
        );

        approvals.put(approvalId, reviewed);

        return reviewed;
    }

}
