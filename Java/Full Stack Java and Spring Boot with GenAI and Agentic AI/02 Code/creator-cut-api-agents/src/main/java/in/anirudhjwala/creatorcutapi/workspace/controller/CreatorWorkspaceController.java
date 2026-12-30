package in.anirudhjwala.creatorcutapi.workspace.controller;

import in.anirudhjwala.creatorcutapi.workspace.dto.CreatorProfile;
import in.anirudhjwala.creatorcutapi.workspace.dto.PublishingSlot;
import in.anirudhjwala.creatorcutapi.workspace.dto.RecordingAsset;
import in.anirudhjwala.creatorcutapi.workspace.service.CreatorWorkspaceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/workspace")
public class CreatorWorkspaceController {

    private final CreatorWorkspaceService workspaceService;

    public CreatorWorkspaceController(CreatorWorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    @GetMapping("/recordings/{recordingId}")
    public RecordingAsset recording(@PathVariable String recordingId) {
        return workspaceService.recording(recordingId);
    }

    @GetMapping("/creators/{creatorId}")
    public CreatorProfile creator(@PathVariable String creatorId) {
        return workspaceService.creator(creatorId);
    }

    @GetMapping("/creators/{creatorId}/open-slots")
    public List<PublishingSlot> openSlots(@PathVariable String creatorId) {
        return workspaceService.openSlots(creatorId);
    }

}
