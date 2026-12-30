package in.anirudhjwala.creatorworkspacemcp.dto;

import java.time.LocalDate;

public record PublishingSlot(
        String id,
        Platform platform,
        LocalDate publishDate
) {
}
