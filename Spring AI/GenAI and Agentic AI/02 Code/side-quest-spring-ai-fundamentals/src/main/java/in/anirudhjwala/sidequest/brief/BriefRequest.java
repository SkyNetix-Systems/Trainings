package in.anirudhjwala.sidequest.brief;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BriefRequest(
        @NotBlank @Size(max = 2000) String idea
) {
}
