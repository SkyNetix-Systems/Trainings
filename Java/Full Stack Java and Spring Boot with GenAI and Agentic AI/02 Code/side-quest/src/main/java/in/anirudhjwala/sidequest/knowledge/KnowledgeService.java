package in.anirudhjwala.sidequest.knowledge;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class KnowledgeService {
    private final VectorStore vectorStore;
    private final TokenTextSplitter splitter = TokenTextSplitter.builder()
            .withChunkSize(500)
            .withMinChunkSizeChars(200)
            .withMinChunkLengthToEmbed(20)
            .withMaxNumChunks(100)
            .withKeepSeparator(true)
            .build();

    public KnowledgeService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    /*
    public int index(KnowledgeDocumentRequest request) {
        var document = new Document(
                request.content(),
                Map.of(
                        "projectId", request.projectId(),
                        "source", request.source()
                )
        );

        vectorStore.add(List.of(document));

        return 1;
    } */

    public int index(KnowledgeDocumentRequest request) {
        var sourceDocument = new Document(
                request.content(),
                Map.of(
                        "projectId", request.projectId(),
                        "source", request.source()
                )
        );

        var chucks = splitter.apply(List.of(sourceDocument));
        vectorStore.add(chucks);

        return chucks.size();
    }

    public List<KnowledgeMatch> search(String projectId, String query) {
        return searchDocuments(projectId, query)
                .stream()
                .map(document -> new KnowledgeMatch(
                        document.getId(),
                        String.valueOf(document.getMetadata().get("source")),
                        document.getText(),
                        document.getScore()
                        )
                ).toList();
    }

    public List<Document> searchDocuments(String projectId, String query) {
        return vectorStore.similaritySearch(
                SearchRequest.builder()
                        .query(query)
                        .topK(5)
                        .similarityThreshold(0.45)
                        .filterExpression("projectId == '" + projectId + "'")
                        .build()
        );
    }
}
