package in.anirudhjwala.creatorcutapi.evaluation;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/agent-evaluation")
public class ScenarioEvaluationController {
    private final ScenarioEvaluationService evaluationService;

    public ScenarioEvaluationController(ScenarioEvaluationService evaluationService) {
        this.evaluationService = evaluationService;
    }

    @PostMapping("/three-post-week")
    public ScenarioEvaluation runThreePostWeek() {
        return evaluationService.runThreePostScenario();
    }

}
