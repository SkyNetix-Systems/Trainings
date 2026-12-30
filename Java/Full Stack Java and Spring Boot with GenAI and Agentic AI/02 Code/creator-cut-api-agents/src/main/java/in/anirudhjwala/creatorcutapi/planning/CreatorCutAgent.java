package in.anirudhjwala.creatorcutapi.planning;

import in.anirudhjwala.creatorcutapi.tool.CreatorTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class CreatorCutAgent {
    private final ChatClient agentClient;
    private final ChatClient structuredClient;

    public CreatorCutAgent(
            ChatClient.Builder builder,
            CreatorTools creatorTools
    ) {
        this.agentClient = builder
                .clone()
                .defaultSystem("""
                        You are Creator's cut, a bounded content-planning agent.
                        
                        Inspect the recording and creator guidelines before proposing content.
                        Every idea must cite a real timestamp range returned by the recording tool.
                        Follow creator rules and never invent transcript moments.
                        Request a pending scheduling approval only when the user explicitly asks.
                        
                        When the slate is ready, write a complete planning draft that includes:
                        - recordingId
                        - weeklyTheme
                        - ideas (title, hook, platform, sourceStartTime, sourceEndTime, rationale)
                        - decisionNotes
                        - schedulingStatus
                        """)
                .defaultTools(creatorTools)
                .build();

        this.structuredClient = builder.clone()
                .defaultSystem("""
                        Convert the planning draft into a ContentSlate
                        Use only facts present in the draft
                        and do not invent the timestamps, titles or platforms
                        """)
                .build();
    }

    public CreatorCutResult createSlate(CreatorCutRequest request) {
        var runId = UUID.randomUUID().toString();

        var toolContext = Map.<String, Object>of(
                "creatorId", request.creatorId(),
                "recordingId", request.recordingId(),
                "runId", runId
        );

        var draft = agentClient.prompt()
                .user(request.goal())
                .toolContext(toolContext)
                .call()
                .content();

        var slate = structuredClient.prompt()
                .user(draft)
                .call()
                .entity(ContentSlate.class);

        return new CreatorCutResult(
                runId,
                slate
        );
    }

}
