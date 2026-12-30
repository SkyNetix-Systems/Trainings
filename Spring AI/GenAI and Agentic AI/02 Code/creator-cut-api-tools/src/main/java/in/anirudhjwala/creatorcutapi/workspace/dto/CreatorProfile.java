package in.anirudhjwala.creatorcutapi.workspace.dto;

import java.util.List;

public record CreatorProfile(
        String id,
        String displayName,
        String voice,
        List<String> contentRules
) {
}
