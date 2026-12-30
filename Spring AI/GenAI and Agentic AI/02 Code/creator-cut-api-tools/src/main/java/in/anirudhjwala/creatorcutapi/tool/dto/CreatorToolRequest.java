package in.anirudhjwala.creatorcutapi.tool.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreatorToolRequest(
        @NotBlank @Pattern(regexp = "[a-z0-9-]{1,80}")
        String creatorId,

        @NotBlank @Pattern(regexp = "[a-z0-9-]{1,80}")
        String recordingId,

        @NotBlank @Size(max = 300)
        String question
) {
}
