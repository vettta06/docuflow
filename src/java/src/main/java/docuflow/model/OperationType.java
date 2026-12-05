package docuflow.model;

import java.util.List;

public class OperationType {
    private final Long id;
    private String code;
    private String name;
    private String description;
    private final List<RequiredDocument> requiredDocuments;

    public OperationType(Long id, String code, String name, String description,
                         List<RequiredDocument> requiredDocuments) {
        this.id = id; this.code = code; this.name = name; this.description = description;
        this.requiredDocuments = requiredDocuments == null ? List.of() : List.copyOf(requiredDocuments);
    }
    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public List<RequiredDocument> getRequiredDocuments() { return requiredDocuments; }
    public void setCode(String code) { this.code = code; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
}
