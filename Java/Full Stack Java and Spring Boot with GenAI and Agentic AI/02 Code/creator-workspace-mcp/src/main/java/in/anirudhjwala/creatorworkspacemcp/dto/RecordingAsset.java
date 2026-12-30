package in.anirudhjwala.creatorworkspacemcp.dto;

import java.util.List;

public record RecordingAsset(
        String id,
        String title,
        int durationSeconds,
        List<TranscriptMoment> moments
) {
}
