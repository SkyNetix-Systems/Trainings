package com.app.hrclient.configuration;

import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ToolLoggingConfiguration {

    @Bean
    public ApplicationRunner logDiscoveredTools (
            SyncMcpToolCallbackProvider toolCallbackProvider
    ) {

        return args -> {
            System.out.println("Discovered MCP tools:");

            for (var toolCallback : toolCallbackProvider.getToolCallbacks() ) {
                var definition = toolCallback.getToolDefinition();

                System.out.println( "- " + definition.name() + ": " + definition.description() );
            }
        };
    }
}
