package provider;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

public class PlainTextAssistant {
    static void main() {
        // Loaded our values from env
        OpenAIClient client = OpenAIOkHttpClient.fromEnv();

        // User input
        var request = ChatCompletionCreateParams.builder()
                .model(ChatModel.GPT_4O_MINI)
                .addUserMessage("Suggest one chai for evening after coding in Java")
                .build();

        // Call our AI provider
        var response = client.chat().completions().create(request);
        var answer = response.choices().getFirst()
                .message()
                .content()
                .orElse("The model returned no output");

        System.out.println(answer);
    }
}
