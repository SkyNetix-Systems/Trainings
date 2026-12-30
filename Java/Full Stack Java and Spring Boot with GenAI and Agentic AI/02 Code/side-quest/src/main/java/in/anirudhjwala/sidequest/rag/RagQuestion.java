package in.anirudhjwala.sidequest.rag;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RagQuestion(
        @NotBlank @Pattern(regexp = "[a-zA-Z0-9_-]{1,80}") String projectId,
        @NotBlank @Size(max = 1_000) String question
) {
}
