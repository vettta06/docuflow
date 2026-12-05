package docuflow.rules;

public class FallbackDocumentTypeRule implements DocumentTypeRule {
    @Override public boolean matches(String text) { return true; }
    @Override public String getDocumentType() { return "OTHER"; }
}
