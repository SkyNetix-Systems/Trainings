package in.anirudhjwala.sidequest.rag;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rag")
public class RagController {
    private final RagService ragService;

    public RagController(RagService ragService) {
        this.ragService = ragService;
    }

    @PostMapping("/manual")
    public GroundedAnswer manual(@Valid @RequestBody RagQuestion ragQuestion) {
        return ragService.answerManually(ragQuestion.projectId(), ragQuestion.question());
    }

    @PostMapping("/advisor")
    public GroundedAnswer advisory(@Valid @RequestBody RagQuestion ragQuestion) {
        return ragService.answerWithAdvisor(ragQuestion.projectId(), ragQuestion.question());
    }
}
