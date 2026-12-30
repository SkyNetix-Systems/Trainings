package in.anirudhjwala.creatorcutapi.planning;

import java.util.List;

public record ContentSlate(
        String recordingId,
        String weeklyTheme,
        List<ContentIdea> ideas,
        List<String> decisionNotes,
        String schedulingStatus
) {
}
