package in.anirudhjwala.creatorcutapi.workspace.service;

import in.anirudhjwala.creatorcutapi.workspace.dto.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class CreatorWorkspaceService {

    // Mock data
    private final Map<String, RecordingAsset> recordings = Map.of(
            "jaipur-food-walk",
            new RecordingAsset(
                    "jaipur-food-walk",
                    "Jaipur Street Food Under Rs 500",
                    2_760,
                    List.of(
                            new TranscriptMoment(95, 148,
                                    "The challenge: eat across Jaipur for an entire evening under Rs 500"),
                            new TranscriptMoment(410, 472,
                                    "A tea seller explains why kulhad chai tastes different"),
                            new TranscriptMoment(920, 988,
                                    "The first bite of pyaaz kachori and an honest spice reaction"),
                            new TranscriptMoment(1_510, 1_584,
                                    "Comparing tourist prices with the local market price"),
                            new TranscriptMoment(2_320, 2_395,
                                    "The final budget breakdown and the favorite stop")
                    )
            )
    );

    private final Map<String, CreatorProfile> creators = Map.of(
            "chai-trails",
            new CreatorProfile(
                    "chai-trails",
                    "Chai Trails",
                    "Curious, warm and practical; make viewers feel like they are exploring with a friend",
                    List.of(
                            "Do not use fake reactions or exaggerated claims",
                            "Mention price and location when the source supports it",
                            "Every clip must make sense without the full recording",
                            "Do not add health or safety claims that are absent from the recording"
                    )
            )
    );

    private final Map<String, List<PublishingSlot>> calendars = Map.of(
            "chai-trails",
            List.of(
                    new PublishingSlot("slot-mon-shorts", Platform.YOUTUBE_SHORTS,
                            LocalDate.of(2026, 9, 14)),
                    new PublishingSlot("slot-wed-reels", Platform.INSTAGRAM_REELS,
                            LocalDate.of(2026, 9, 16)),
                    new PublishingSlot("slot-fri-linkedin", Platform.LINKEDIN,
                            LocalDate.of(2026, 9, 18))
            )
    );

    public RecordingAsset recording(String recordingId) {
        var recording = recordings.get(recordingId);

        if (recording == null) {
            throw new IllegalArgumentException("No recording with id " + recordingId);
        }

        return recording;
    }

    public CreatorProfile creator(String creatorId) {
        var creator =  creators.get(creatorId);

        if (creator == null) {
            throw  new IllegalArgumentException("No creator with id " + creatorId);
        }

        return creator;
    }

    public List<PublishingSlot> openSlots(String creatorId) {
        creator(creatorId);

        return calendars.getOrDefault(creatorId, List.of());
    }

    public PublishingSlot requireSlot(String creatorId, String slotId) {
        return openSlots(creatorId)
                .stream()
                .filter(slot -> slot.id().equals(slotId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Slot with id " + slotId + " does not exist"));
    }

}
