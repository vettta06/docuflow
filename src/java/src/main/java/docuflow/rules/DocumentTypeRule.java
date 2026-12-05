package docuflow.rules;

public interface DocumentTypeRule {
    boolean matches(String text);
    String getDocumentType();
}
