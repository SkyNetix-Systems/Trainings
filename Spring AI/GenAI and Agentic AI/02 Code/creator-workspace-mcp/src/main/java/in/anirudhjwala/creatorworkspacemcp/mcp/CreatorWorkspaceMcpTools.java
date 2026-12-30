package in.anirudhjwala.creatorworkspacemcp.mcp;

import in.anirudhjwala.creatorworkspacemcp.dto.CreatorProfile;
import in.anirudhjwala.creatorworkspacemcp.dto.PublishingSlot;
import in.anirudhjwala.creatorworkspacemcp.dto.RecordingAsset;
import in.anirudhjwala.creatorworkspacemcp.service.CreatorWorkspaceService;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CreatorWorkspaceMcpTools {
    private final CreatorWorkspaceService workspaceService;

    public CreatorWorkspaceMcpTools(CreatorWorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    @McpTool(
            name = "get_recordings",
            description = "Get one recording and its timestamps transcript moments",
            generateOutputSchema = true,
            annotations = @McpTool.McpAnnotations(
                    readOnlyHint = true,
                    destructiveHint = false,
                    idempotentHint = true,
                    openWorldHint = false
            )
    )
    public RecordingAsset recording(
            @McpToolParam(description = "Recording identifier", required = true)
            String recordingId
    ) {
        return workspaceService.recording(recordingId);
    }

    @McpTool(
            name = "get_creator_guidelines",
            description = "Get one creator's voice and content rules",
            generateOutputSchema = true,
            annotations = @McpTool.McpAnnotations(
                    readOnlyHint = true,
                    destructiveHint = false,
                    idempotentHint = true,
                    openWorldHint = false
            )
    )
    public CreatorProfile creatorGuidelines(
            @McpToolParam(description = "Creator identifier", required = true)
            String creatorId
    ) {
        return workspaceService.creator(creatorId);
    }

    @McpTool(
            name = "list_open_publishing_slots",
            description = "List open publishing slots for one creator",
            generateOutputSchema = true,
            annotations = @McpTool.McpAnnotations(
                    readOnlyHint = true,
                    destructiveHint = false,
                    idempotentHint = true,
                    openWorldHint = false
            )
    )
    public List<PublishingSlot> publishingSlots(
            @McpToolParam(description = "Creator identifier", required = true)
            String creatorId
    ) {
        return workspaceService.openSlots(creatorId);
    }
}
