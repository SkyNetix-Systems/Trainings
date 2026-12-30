package in.anirudhjwala.sidequest.brief;

import java.util.List;

public record ProductBrief(
        String name,
        String problem,
        List<String> targetUsers,
        List<String> coreFeatures,
        List<String> risks,
        List<String> firstMilestones
) {
}
