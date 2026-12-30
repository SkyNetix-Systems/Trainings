package in.anirudhjwala.creatorcutapi.approval;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/schdule-approvals")
public class ScheduleApprovalController {

    private final ScheduleApprovalService approvalService;

    public ScheduleApprovalController(ScheduleApprovalService approvalService) {
        this.approvalService = approvalService;
    }

    @GetMapping("/{approvalId}")
    public ScheduleApproval find(@PathVariable String approvalId){
        return approvalService.find(approvalId);
    }

    @PostMapping
    public ScheduleApproval request(
            @Valid @RequestBody ScheduleApprovalRequest request
    ) {
        return approvalService.request(
                request.creatorId(),
                request.recordingId(),
                request.contentTitle(),
                request.slotId()
        );
    }

    @PostMapping("/{approvalId}/review")
    public ScheduleApproval review(
            @PathVariable String approvalId,
            @Valid @RequestBody ScheduleApprovalReviewRequest request
    ) {
        return approvalService.review(
                approvalId,
                request.decision(),
                request.reviewerId()
        );
    }

}
