package in.anirudhjwala.creatorcutapi.planning;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreatorCutRequest(
        @NotBlank @Pattern(regexp = "[a-z0-9-]{1,80}")
        String creatorId,

        @NotBlank @Pattern(regexp = "[a-z0-9-]{1,80}")
        String recordingId,

        @NotBlank @Size(max = 500)
        String goal
) {
}
