package in.anirudhjwala.creatorscutapimcphost.controller;

import in.anirudhjwala.creatorscutapimcphost.dto.McpCreatorCutRequest;
import in.anirudhjwala.creatorscutapimcphost.dto.McpCreatorCutResult;
import in.anirudhjwala.creatorscutapimcphost.service.McpCreatorCutAgent;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mcp/creator-cuts")
public class McpCreatorCutController {
    private final McpCreatorCutAgent agent;

    public McpCreatorCutController(McpCreatorCutAgent agent) {
        this.agent = agent;
    }

    @PostMapping
    public McpCreatorCutResult create(
            @Valid @RequestBody McpCreatorCutRequest request
            ) {
        return agent.create(request);
    }
}
