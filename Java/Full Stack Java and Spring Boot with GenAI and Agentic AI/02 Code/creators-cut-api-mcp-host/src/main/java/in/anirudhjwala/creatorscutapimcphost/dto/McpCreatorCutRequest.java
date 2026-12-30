package in.anirudhjwala.creatorscutapimcphost.dto;

import jakarta.validation.constraints.NotBlank;

public record McpCreatorCutRequest(
        @NotBlank String creatorId,
        @NotBlank String recordingId,
        @NotBlank String goal
) {
}
