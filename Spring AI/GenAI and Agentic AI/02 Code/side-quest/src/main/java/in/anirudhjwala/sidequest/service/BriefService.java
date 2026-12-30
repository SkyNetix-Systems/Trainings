package in.anirudhjwala.sidequest.service;

import in.anirudhjwala.sidequest.brief.ProductBrief;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class BriefService {
    private final ChatClient chatClient;

    public BriefService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public ProductBrief create(String idea) {
        return chatClient.prompt()
                .user(user -> user
                        .text("""
                            Turn this rough software idea into a focused product itself
                            and return a practical features, risks and first milestones
                        
                            Idea: {idea}
                            """)
                        .param("idea", idea)
                )
                .call()
                .entity(
                        ProductBrief.class,
                        options -> options
                                .useProviderStructuredOutput()
                                .validateSchema()
                );
    }

    public Flux<String> createStreamingResponse(String idea) {
        return chatClient.prompt()
                .user(user -> user
                        .text("""
                            Turn this rough software idea into a focused product itself
                            and return a practical features, risks and first milestones
                        
                            Idea: {idea}
                            """)
                        .param("idea", idea)
                )
                .stream()
                .content();
    }

    public String reviewScreenshot(byte[] image, MediaType mediaType) {
        return chatClient.prompt()
                .user(user -> user.text("""
                        Review this product screen for clarity and hierarchy and launch blocker
                        """)
                        .media(mediaType, new ByteArrayResource(image))
                )
                .call()
                .content();
    }
}
