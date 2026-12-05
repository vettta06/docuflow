package docuflow.model;

import java.time.LocalDateTime;

public class Comment {
    private final Long id;
    private final Long documentId;
    private final Long operationId;
    private String text;
    private final LocalDateTime createdAt;
    private final Long authorId;

    public Comment(Long id, Long documentId, Long operationId, String text,
                   LocalDateTime createdAt, Long authorId) {
        this.id = id; this.documentId = documentId; this.operationId = operationId;
        this.text = text; this.createdAt = createdAt == null ? LocalDateTime.now() : createdAt;
        this.authorId = authorId;
    }
    public Long getId() { return id; }
    public Long getDocumentId() { return documentId; }
    public Long getOperationId() { return operationId; }
    public String getText() { return text; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Long getAuthorId() { return authorId; }
    public void edit(String text) { this.text = text; }
}
