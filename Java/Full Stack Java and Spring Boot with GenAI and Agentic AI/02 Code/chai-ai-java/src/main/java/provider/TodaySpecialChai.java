package provider;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.responses.ResponseCreateParams;
import com.openai.models.responses.ResponseFunctionToolCall;
import com.openai.models.responses.ResponseInputItem;
import com.openai.models.responses.ResponseOutputItem;

import java.util.ArrayList;
import java.util.List;

public class TodaySpecialChai {
    @JsonClassDescription("Gets today's chai special")
    public static final class GetTodaySpecial {
        public String item;

        public String exec() {
            return "Today's chai special is adrak chai for Rs. 50/-";
        }
    }

    static void main() {
        // Loaded our values from env
        OpenAIClient client = OpenAIOkHttpClient.fromEnv();
        List<ResponseInputItem> messages = new ArrayList<>();

        messages.add(
                ResponseInputItem.ofMessage(
                        ResponseInputItem.Message.builder()
                                .role(ResponseInputItem.Message.Role.USER)
                                .addInputTextContent("What's today's chai special? Use the tool for answering")
                                .build()
                )
        );

        var request = ResponseCreateParams.builder()
                .model(ChatModel.GPT_4O_MINI)
                .addTool(GetTodaySpecial.class)
                .input(ResponseCreateParams.Input.ofResponse(messages));

        client.responses()
                .create(request.build())
                .output()
                .stream()
                .filter(ResponseOutputItem::isFunctionCall)
                .map(ResponseOutputItem::asFunctionCall)
                .forEach(call -> addToolResult(messages, call));

        request.input(ResponseCreateParams.Input.ofResponse(messages));

        client.responses()
                .create(request.build())
                .output()
                .stream()
                .flatMap(item -> item.message().stream())
                .flatMap(message -> message.content().stream())
                .flatMap(content -> content.outputText().stream())
                .forEach(output -> System.out.println(output.text()));
    }

    private static void addToolResult(List<ResponseInputItem> messages, ResponseFunctionToolCall call) {
        var tool = call.arguments(GetTodaySpecial.class);
        var result = tool.exec();

        messages.add(ResponseInputItem.ofFunctionCall(call));

        messages.add(
                ResponseInputItem.ofFunctionCallOutput(
                        ResponseInputItem.FunctionCallOutput.builder()
                                .callId(call.callId())
                                .output(result)
                                .build()
                )
        );
    }
}
