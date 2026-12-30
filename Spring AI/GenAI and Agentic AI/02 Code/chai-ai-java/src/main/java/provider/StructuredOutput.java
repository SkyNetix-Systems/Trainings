package provider;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.responses.ResponseCreateParams;
import com.openai.models.responses.StructuredResponseCreateParams;
import types.ChaiSuggestion;

public class StructuredOutput {
    static void main() {
        // Loaded our values from env
        OpenAIClient client = OpenAIOkHttpClient.fromEnv();

        // Building user prompt
        StructuredResponseCreateParams<ChaiSuggestion> request = ResponseCreateParams.builder()
                .model(ChatModel.GPT_4O_MINI)
                .instructions("Suggest a chai for a rainy evening. Keep the reason precise")
                .input("The user doesn't like ginger at all")
                .text(ChaiSuggestion.class)
                .build();

        // Stream the output
        try (var aiOutputStream = client.responses().createStreaming(request)) {
            aiOutputStream
                    .stream()
                    .flatMap(event -> event.outputTextDelta().stream())
                    .forEach(delta -> System.out.print(delta.delta()));
        }
    }
}
