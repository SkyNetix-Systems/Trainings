package in.anirudhjwala.creatorcutapi.tool.controller;

import in.anirudhjwala.creatorcutapi.tool.dto.CreatorToolRequest;
import in.anirudhjwala.creatorcutapi.tool.service.CreatorToolAssistant;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/creator-tools")
public class CreatorToolController {
    private final CreatorToolAssistant assistant;

    public CreatorToolController(CreatorToolAssistant assistant) {
        this.assistant = assistant;
    }

    @PostMapping("/ask")
    public String ask(@Valid @RequestBody CreatorToolRequest request) {
        return assistant.ask(request);
    }

}
