package in.anirudhjwala.sidequest.conversation;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/conversations")
public class ConversationController {
    private final ConversationService conversationService;

    public ConversationController(ConversationService conversationService) {
        this.conversationService = conversationService;
    }

    @PostMapping
    Map<String, String> chat(@Valid @RequestBody ConversationRequest conversationRequest) {
        return Map.of(
                "answer",
                conversationService.chat(
                        conversationRequest.conversationId(),
                        conversationRequest.message()
                )
        );
    }

    @DeleteMapping("/{conversationId}")
    ResponseEntity<Void> clear(@Valid @PathVariable("conversationId") String conversationId) {
        conversationService.clear(conversationId);
        return ResponseEntity.noContent().build();
    }
}
