package in.anirudhjwala.sidequest.controller;

import in.anirudhjwala.sidequest.brief.BriefRequest;
import in.anirudhjwala.sidequest.brief.ProductBrief;
import in.anirudhjwala.sidequest.service.BriefService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;

import java.io.IOException;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/briefs")
public class BriefController {
    private final BriefService briefService;

    private final long MAX_IMAGE_SIZE = 5 * 1024 * 1024;
    private final Set<String> SUPPORTED_IMAGE_TYPES = Set.of(
            MediaType.IMAGE_JPEG_VALUE,
            MediaType.IMAGE_PNG_VALUE
    );

    public BriefController(BriefService briefService) {
        this.briefService = briefService;
    }

    @PostMapping
    ProductBrief createBrief(@Valid @RequestBody BriefRequest briefRequest) {
        return briefService.create(briefRequest.idea());
    }

    @PostMapping(value = "/pitch", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    Flux<String> streamingBrief(@Valid @RequestBody BriefRequest briefRequest) {
        return briefService.createStreamingResponse(briefRequest.idea());
    }

    @PostMapping(value = "/screen-review", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    Map<String, String> reviewScreenshot(@RequestParam("image") MultipartFile image) throws IOException {
        if (image.isEmpty() || image.getContentType() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Empty file cannot be processed"
            );
        }

        if (image.getSize() > MAX_IMAGE_SIZE) {
            throw new ResponseStatusException(
                    HttpStatusCode.valueOf(413),
                    "The image must be less than 5 MB"
            );
        }

        if (!SUPPORTED_IMAGE_TYPES.contains(image.getContentType())) {
            throw new ResponseStatusException(
                    HttpStatus.UNSUPPORTED_MEDIA_TYPE,
                    "The image can be only JPEG or PNG"
            );
        }

        var mediaType = MediaType.parseMediaType(image.getContentType());
        return Map.of("review", briefService.reviewScreenshot(image.getBytes(), mediaType));
    }
}
