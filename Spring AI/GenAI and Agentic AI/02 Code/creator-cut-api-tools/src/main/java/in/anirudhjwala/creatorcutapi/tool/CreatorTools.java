package in.anirudhjwala.creatorcutapi.tool;

import in.anirudhjwala.creatorcutapi.approval.ScheduleApproval;
import in.anirudhjwala.creatorcutapi.approval.ScheduleApprovalService;
import in.anirudhjwala.creatorcutapi.workspace.dto.CreatorProfile;
import in.anirudhjwala.creatorcutapi.workspace.dto.PublishingSlot;
import in.anirudhjwala.creatorcutapi.workspace.dto.RecordingAsset;
import in.anirudhjwala.creatorcutapi.workspace.service.CreatorWorkspaceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CreatorTools {

    private static final Logger log = LoggerFactory.getLogger(CreatorTools.class);

    private final CreatorWorkspaceService workspaceService;
    private final ScheduleApprovalService approvalService;

    public CreatorTools(
            CreatorWorkspaceService workspaceService,
            ScheduleApprovalService approvalService
    ) {
        this.workspaceService = workspaceService;
        this.approvalService = approvalService;
    }

    // util
    private static String contextValue(ToolContext context, String key) {
        var value = context.getContext().get(key);

        if (!(value instanceof String text) || text.isBlank()) {
            throw  new IllegalArgumentException("missing tool context: " + key);
        }

        return text;
    }

    // Tools
    @Tool(description = "Read the selected recording and its timestamped transcript moments")
    public RecordingAsset inspectRecording(ToolContext context) {
        var recordingId = contextValue(context, "recordingId");
        log.info("Tool called :: inspecting recording {}", recordingId);
        return workspaceService.recording(recordingId);
    }

    @Tool(description = "Read the selected creator's voice and non-negotiable content rules")
    public CreatorProfile inspectCreatorGuidelines(ToolContext context) {
        var creatorId = contextValue(context, "creatorId");
        log.info("Tool called: inspectCreatorGuidelines, creatorId={}", creatorId);
        return workspaceService.creator(creatorId);
    }

    @Tool(description = "List open publishing slots belonging to the selected creator")
    public List<PublishingSlot> listOpenPublishingSlots(ToolContext context) {
        var creatorId = contextValue(context, "creatorId");
        log.info("Tool called: listOpenPublishingSlots, creatorId={}", creatorId);
        return workspaceService.openSlots(creatorId);
    }

    @Tool(description = """
            Create a pending creator-review request for one content item,
            This does not schedule or publish content.
            """)
    public ScheduleApproval requestScheduleApproval(
            @ToolParam(description = "Exact title of the proposed content item")
            String contentTitle,
            @ToolParam(description = "Identifier returned by listOpenPublishingSlots")
            String slotId,
            ToolContext context
    ) {
        return approvalService.request(
                contextValue(context, "creatorId"),
                contextValue(context, "recordingId"),
                contentTitle,
                slotId
        );
    }

}
