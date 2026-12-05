package docuflow.model;

import java.time.LocalDateTime;

public class Task {
    private final Long id;
    private final Long operationId;
    private final Long documentId;
    private final Long createdBy;
    private final Long assignedTo;
    private final String documentType;
    private String comment;
    private String status;
    private final LocalDateTime createdAt;
    private LocalDateTime fulfilledAt;

    public Task(Long id, Long operationId, Long documentId, Long createdBy, Long assignedTo,
                String documentType, String comment, String status,
                LocalDateTime createdAt, LocalDateTime fulfilledAt) {
        this.id = id; this.operationId = operationId; this.documentId = documentId;
        this.createdBy = createdBy; this.assignedTo = assignedTo; this.documentType = documentType;
        this.comment = comment; this.status = status;
        this.createdAt = createdAt == null ? LocalDateTime.now() : createdAt; this.fulfilledAt = fulfilledAt;
    }
    public Long getId() { return id; }
    public Long getOperationId() { return operationId; }
    public Long getDocumentId() { return documentId; }
    public Long getCreatedBy() { return createdBy; }
    public Long getAssignedTo() { return assignedTo; }
    public String getDocumentType() { return documentType; }
    public String getComment() { return comment; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getFulfilledAt() { return fulfilledAt; }
    public void complete() { status = "COMPLETED"; fulfilledAt = LocalDateTime.now(); }
    public void setComment(String comment) { this.comment = comment; }
}
