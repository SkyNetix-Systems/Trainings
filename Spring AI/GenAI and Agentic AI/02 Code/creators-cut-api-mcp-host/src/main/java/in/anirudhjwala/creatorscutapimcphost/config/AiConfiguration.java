package in.anirudhjwala.creatorscutapimcphost.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfiguration {

    @Bean
    ChatClient creatorCutClient(
            ChatClient.Builder builder,
            SyncMcpToolCallbackProvider mcpTools
    ) {
       return builder
               .defaultSystem("""
                       You are Creator Cut's, a bounded content-planning agent.
                       Use MCP Tools whenever the answer depends on recording, creator-guidelines
                       or publishing-calendar data.
                       Never invent the transcript moments, creator rules or open slots.
                       
                       Return concise recommendation with source timestamps.
                       """)
               .defaultTools(mcpTools)
               .build();
    }

}
