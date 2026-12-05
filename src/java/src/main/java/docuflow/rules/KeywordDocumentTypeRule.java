package docuflow.rules;

import java.util.List;
import java.util.Locale;

public class KeywordDocumentTypeRule implements DocumentTypeRule {
    private final String documentType;
    private final List<String> keywords;

    public KeywordDocumentTypeRule(String documentType, List<String> keywords) {
        this.documentType = documentType;
        this.keywords = List.copyOf(keywords);
    }
    @Override public boolean matches(String text) {
        String normalized = text == null ? "" : text.toLowerCase(Locale.ROOT);
        return keywords.stream().anyMatch(keyword -> normalized.contains(keyword.toLowerCase(Locale.ROOT)));
    }
    @Override public String getDocumentType() { return documentType; }
}
