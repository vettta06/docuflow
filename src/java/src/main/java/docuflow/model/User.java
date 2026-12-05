package docuflow.model;

import java.time.LocalDateTime;

/** Базовая сущность пользователя системы. */
public abstract class User {
    private final Long id;
    private final String role;
    private String fullName;
    private String email;
    private String phone;
    private String passwordHash;
    private final LocalDateTime createdAt;

    protected User(Long id, String role, String fullName, String email, String phone,
                   String passwordHash, LocalDateTime createdAt) {
        this.id = id;
        this.role = role;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.passwordHash = passwordHash;
        this.createdAt = createdAt == null ? LocalDateTime.now() : createdAt;
    }

    public Long getId() { return id; }
    public String getRole() { return role; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getPasswordHash() { return passwordHash; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public abstract String getRoleName();
}
