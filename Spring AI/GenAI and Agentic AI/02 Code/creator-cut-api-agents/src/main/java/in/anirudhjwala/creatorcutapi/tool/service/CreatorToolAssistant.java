package in.anirudhjwala.creatorcutapi.tool.service;

import in.anirudhjwala.creatorcutapi.tool.CreatorTools;
import in.anirudhjwala.creatorcutapi.tool.dto.CreatorToolRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CreatorToolAssistant {
    private final ChatClient chatClient;

    public CreatorToolAssistant(
            ChatClient.Builder builder,
            CreatorTools creatorTools
    ) {
        this.chatClient = builder
                .defaultSystem("""
                        Answer questions about the selected creator and recording.
                        Use the available tools whenever the answer depends on workspace facts.
                        Never invent transcript moments, creator rules or publishing slots.
                        """)
                .defaultTools(creatorTools)
                .build();
    }

    public String ask(CreatorToolRequest request) {
        return chatClient.prompt()
                .user(request.question())
                .toolContext(
                        Map.of(
                                "creatorId", request.creatorId(),
                                "recordingId", request.recordingId()
                        )
                )
                .call()
                .content();
    }

}
