package docuflow.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Operation {
    private final Long id;
    private final Long typeId;
    private String title;
    private BigDecimal totalAmount;
    private LocalDate operationDate;
    private String status;
    private String completenessStatus;
    private final LocalDateTime createdAt;
    private LocalDateTime acceptedAt;
    private final Long organizationId;
    private final Long createdBy;
    private Long accountantId;

    public Operation(Long id, Long typeId, String title, BigDecimal totalAmount, LocalDate operationDate,
                     String status, String completenessStatus, LocalDateTime createdAt,
                     LocalDateTime acceptedAt, Long organizationId, Long createdBy, Long accountantId) {
        this.id = id; this.typeId = typeId; this.title = title; this.totalAmount = totalAmount;
        this.operationDate = operationDate; this.status = status; this.completenessStatus = completenessStatus;
        this.createdAt = createdAt == null ? LocalDateTime.now() : createdAt; this.acceptedAt = acceptedAt;
        this.organizationId = organizationId; this.createdBy = createdBy; this.accountantId = accountantId;
    }
    public Long getId() { return id; }
    public Long getTypeId() { return typeId; }
    public String getTitle() { return title; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public LocalDate getOperationDate() { return operationDate; }
    public String getStatus() { return status; }
    public String getCompletenessStatus() { return completenessStatus; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getAcceptedAt() { return acceptedAt; }
    public Long getOrganizationId() { return organizationId; }
    public Long getCreatedBy() { return createdBy; }
    public Long getAccountantId() { return accountantId; }
    public void setStatus(String status) { this.status = status; }
    public void setAcceptedAt(LocalDateTime acceptedAt) { this.acceptedAt = acceptedAt; }
    public void setAccountantId(Long accountantId) { this.accountantId = accountantId; }
    public void setCompletenessStatus(String status) { this.completenessStatus = status; }

    public List<String> checkCompleteness(List<RequiredDocument> required, List<Document> uploaded) {
        Set<String> uploadedTypes = new HashSet<>();
        if (uploaded != null) {
            for (Document document : uploaded) {
                if (document.getDocumentType() != null) uploadedTypes.add(document.getDocumentType());
            }
        }
        List<String> missing = new ArrayList<>();
        if (required != null) {
            for (RequiredDocument requirement : required) {
                if (requirement.isMandatory() && !uploadedTypes.contains(requirement.getDocumentType())) {
                    missing.add(requirement.getDocumentType());
                }
            }
        }
        completenessStatus = missing.isEmpty() ? "COMPLETE" : "INCOMPLETE";
        return missing;
    }
}
