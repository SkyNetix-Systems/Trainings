package in.anirudhjwala.creatorcutapi.planning;

import in.anirudhjwala.creatorcutapi.workspace.dto.Platform;

public record ContentIdea(
        String title,
        String hook,
        Platform platform,
        int sourceStartSecond,
        int sourceEndSecond,
        String rationale
) {
}
