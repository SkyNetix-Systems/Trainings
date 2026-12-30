package in.anirudhjwala.creatorcutapi.workspace.dto;

import java.time.LocalDate;

public record PublishingSlot(
        String id,
        Platform platform,
        LocalDate publishedDate
) {
}
