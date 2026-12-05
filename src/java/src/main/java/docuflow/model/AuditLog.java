package docuflow.model;

import java.time.LocalDateTime;

public class AuditLog {
    private final Long id;
    private final Long userId;
    private final String entityType;
    private final Long entityId;
    private final String action;
    private final String oldValue;
    private final String newValue;
    private final LocalDateTime createdAt;

    public AuditLog(Long id, Long userId, String entityType, Long entityId, String action,
                    String oldValue, String newValue, LocalDateTime createdAt) {
        this.id = id; this.userId = userId; this.entityType = entityType; this.entityId = entityId;
        this.action = action; this.oldValue = oldValue; this.newValue = newValue;
        this.createdAt = createdAt == null ? LocalDateTime.now() : createdAt;
    }
    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getEntityType() { return entityType; }
    public Long getEntityId() { return entityId; }
    public String getAction() { return action; }
    public String getOldValue() { return oldValue; }
    public String getNewValue() { return newValue; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
