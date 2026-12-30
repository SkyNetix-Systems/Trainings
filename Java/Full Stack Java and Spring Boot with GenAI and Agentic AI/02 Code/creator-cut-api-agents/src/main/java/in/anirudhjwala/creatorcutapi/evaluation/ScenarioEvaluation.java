package in.anirudhjwala.creatorcutapi.evaluation;

import in.anirudhjwala.creatorcutapi.planning.CreatorCutResult;

import java.util.List;

public record ScenarioEvaluation(
        String scenarioId,
        CreatorCutResult result,
        List<EvaluationCheck> checks
) {
}
