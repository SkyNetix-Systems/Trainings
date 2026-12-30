package in.anirudhjwala.sidequest.rag;

import java.util.List;

public record GroundedAnswer(
        String answer,
        List<SourceReference> sources
) {
}
