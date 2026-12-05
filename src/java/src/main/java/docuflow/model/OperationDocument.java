package docuflow.model;

import java.time.LocalDateTime;

public class OperationDocument {
    private final Long id;
    private final Long operationId;
    private final Long documentId;
    private final LocalDateTime addedAt;

    public OperationDocument(Long id, Long operationId, Long documentId, LocalDateTime addedAt) {
        this.id = id; this.operationId = operationId; this.documentId = documentId;
        this.addedAt = addedAt == null ? LocalDateTime.now() : addedAt;
    }
    public Long getId() { return id; }
    public Long getOperationId() { return operationId; }
    public Long getDocumentId() { return documentId; }
    public LocalDateTime getAddedAt() { return addedAt; }
}
