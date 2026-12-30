package in.anirudhjwala.sidequest.rag;

public record SourceReference(
        String documentId,
        String source,
        Double score
) {
}
