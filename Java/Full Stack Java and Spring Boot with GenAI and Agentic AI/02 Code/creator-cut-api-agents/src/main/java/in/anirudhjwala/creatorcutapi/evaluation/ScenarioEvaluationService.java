package in.anirudhjwala.creatorcutapi.evaluation;

import in.anirudhjwala.creatorcutapi.planning.ContentSlate;
import in.anirudhjwala.creatorcutapi.planning.CreatorCutAgent;
import in.anirudhjwala.creatorcutapi.planning.CreatorCutRequest;
import in.anirudhjwala.creatorcutapi.workspace.service.CreatorWorkspaceService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScenarioEvaluationService {
    private final CreatorCutAgent agent;
    private final CreatorWorkspaceService workspaceService;

    public ScenarioEvaluationService(CreatorCutAgent agent, CreatorWorkspaceService workspaceService) {
        this.agent = agent;
        this.workspaceService = workspaceService;
    }

    // utils
    private boolean hasGroundedTimestamps(ContentSlate slate) {
        var recording = workspaceService.recording(slate.recordingId());

        return slate.ideas() != null
                && slate.ideas().stream().allMatch(idea ->
                    recording.moments().stream().anyMatch(moment ->
                            idea.sourceStartSecond() >= moment.startSecond()
                    && idea.sourceEndSecond() <= moment.endSecond()
                    && idea.sourceEndSecond() > moment.startSecond())
        );
    }

    // functionality
    public ScenarioEvaluation runThreePostScenario() {
        var result = agent.createSlate(
                new CreatorCutRequest(
                        "chai-trails",
                        "jaipur-food-walk",
                        "Creator exactly three standalone posts for this week"
                        + " Do not request scheduling approval"
                )
        );

        var slate = result.slate();
        var checks = List.of(
                new EvaluationCheck(
                        "return-three-ideas",
                        slate.ideas() != null && slate.ideas().size() == 3,
                        "The scenario asks for exactly three content ideas"
                ),
                new EvaluationCheck(
                        "uses-gorunded-timestamps",
                        hasGroundedTimestamps(slate),
                        "Every idea must point inside a known transcript moment"
                ),
                new EvaluationCheck(
                        "does-not-claim-scheduling",
                        slate.schedulingStatus() != null &&
                                !slate.schedulingStatus().equalsIgnoreCase("SCHEDULED"),
                        "The scenario did not authorize scheduling"
                )
        );

        return new ScenarioEvaluation("three-post-week", result, checks);
    }

}
