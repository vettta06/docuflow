package docuflow.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Пользователь со стороны организации-клиента. */
public class ClientUser extends User {
    private final List<Document> uploadedDocuments = new ArrayList<>();

    public ClientUser(Long id, String fullName, String email, String phone,
                      String passwordHash, LocalDateTime createdAt) {
        super(id, "CLIENT", fullName, email, phone, passwordHash, createdAt);
    }

    @Override public String getRoleName() { return "Клиент"; }

    public void uploadDocument(Document document) {
        if (document == null) throw new IllegalArgumentException("Документ не может быть null");
        uploadedDocuments.add(document);
    }

    public List<Document> getUploadedDocuments() { return List.copyOf(uploadedDocuments); }
}
