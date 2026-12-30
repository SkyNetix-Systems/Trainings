package in.anirudhjwala.sidequest.knowledge;

public record KnowledgeMatch(
        String documentId,
        String source,
        String text,
        Double score
) {
}
