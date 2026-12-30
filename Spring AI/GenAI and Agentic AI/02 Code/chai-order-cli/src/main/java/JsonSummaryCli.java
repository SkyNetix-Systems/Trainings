import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

public class JsonSummaryCli {
    static void main() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();

        Map<String, Object> summary = Map.of(
                "course", "Backend engineer",
                "platform", "udemy",
                "lessons", 500
        );

        String json = objectMapper.writeValueAsString(summary);
        System.out.println(json);
    }
}
