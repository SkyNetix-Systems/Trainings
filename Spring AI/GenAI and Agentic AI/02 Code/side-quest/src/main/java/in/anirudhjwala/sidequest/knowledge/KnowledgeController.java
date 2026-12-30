package in.anirudhjwala.sidequest.knowledge;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/knowledge")
public class KnowledgeController {
    private final KnowledgeService knowledgeService;

    public KnowledgeController(KnowledgeService knowledgeService) {
        this.knowledgeService = knowledgeService;
    }

    @PostMapping
    Map<String, Integer> index(@Valid @RequestBody KnowledgeDocumentRequest request) {
        return Map.of("chunksIndexed", knowledgeService.index(request));
    }

    @GetMapping("/search")
    List<KnowledgeMatch> search(
            @RequestParam @NotBlank String projectId,
            @RequestParam @NotBlank String query) {
        return knowledgeService.search(projectId, query);
    }

}
