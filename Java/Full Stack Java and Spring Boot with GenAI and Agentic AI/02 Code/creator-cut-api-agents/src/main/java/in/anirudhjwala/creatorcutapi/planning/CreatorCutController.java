package in.anirudhjwala.creatorcutapi.planning;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/creator-cut")
public class CreatorCutController {
    private final CreatorCutAgent agent;

    public CreatorCutController(CreatorCutAgent agent) {
        this.agent = agent;
    }

    @PostMapping
    public CreatorCutResult create(
            @Valid @RequestBody CreatorCutRequest request
    ) {
        return agent.createSlate(request);
    }

}
