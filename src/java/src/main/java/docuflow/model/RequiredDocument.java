package docuflow.model;

public class RequiredDocument {
    private final Long id;
    private final String documentType;
    private final boolean mandatory;
    private final Long operationTypeId;

    public RequiredDocument(Long id, String documentType, boolean mandatory, Long operationTypeId) {
        this.id = id; this.documentType = documentType; this.mandatory = mandatory;
        this.operationTypeId = operationTypeId;
    }
    public Long getId() { return id; }
    public String getDocumentType() { return documentType; }
    public boolean isMandatory() { return mandatory; }
    public Long getOperationTypeId() { return operationTypeId; }
}
