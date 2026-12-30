package in.anirudhjwala.creatorscutapimcphost.service;

import in.anirudhjwala.creatorscutapimcphost.dto.McpCreatorCutRequest;
import in.anirudhjwala.creatorscutapimcphost.dto.McpCreatorCutResult;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class McpCreatorCutAgent {
    private final ChatClient chatClient;

    public McpCreatorCutAgent(
            @Qualifier("creatorCutClient") ChatClient chatClient
    ) {
        this.chatClient = chatClient;
    }

    public McpCreatorCutResult create(
            McpCreatorCutRequest request
    ) {
        var runId = UUID.randomUUID().toString();

        var prompt = """
                Creator ID: %s
                Recording ID: %s
                Goal: %s
                """.formatted(
                        request.creatorId(),
                request.recordingId(),
                request.goal()
        );

        var answer = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        return new McpCreatorCutResult(runId, answer);
    }
}
