package docuflow.model;

import docuflow.rules.DocumentTypeRule;
import java.time.LocalDateTime;
import java.util.List;

public class Document {
    private final Long id;
    private String documentType;
    private String status;
    private String filePath;
    private String fileName;
    private Long fileSize;
    private String mimeType;
    private final Long organizationId;
    private final Long uploadedBy;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Document(Long id, String documentType, String status, String filePath, String fileName,
                    Long fileSize, String mimeType, Long organizationId, Long uploadedBy,
                    LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id; this.documentType = documentType; this.status = status;
        this.filePath = filePath; this.fileName = fileName; this.fileSize = fileSize;
        this.mimeType = mimeType; this.organizationId = organizationId; this.uploadedBy = uploadedBy;
        this.createdAt = createdAt == null ? LocalDateTime.now() : createdAt; this.updatedAt = updatedAt;
    }
    public Long getId() { return id; }
    public String getDocumentType() { return documentType; }
    public String getStatus() { return status; }
    public String getFilePath() { return filePath; }
    public String getFileName() { return fileName; }
    public Long getFileSize() { return fileSize; }
    public String getMimeType() { return mimeType; }
    public Long getOrganizationId() { return organizationId; }
    public Long getUploadedBy() { return uploadedBy; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void updateStatus(String status) { this.status = status; this.updatedAt = LocalDateTime.now(); }
    public void setDocumentType(String documentType) { this.documentType = documentType; }
    public String determineDocumentType(String text, List<DocumentTypeRule> rules) {
        if (rules == null) return "OTHER";
        for (DocumentTypeRule rule : rules) {
            if (rule.matches(text)) return rule.getDocumentType();
        }
        return "OTHER";
    }
    public DocumentData extractDocumentData(String text) { return DocumentData.fromText(text); }
}
