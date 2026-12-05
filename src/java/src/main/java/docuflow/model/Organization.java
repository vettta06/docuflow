package docuflow.model;

import java.time.LocalDateTime;

public class Organization {
    private final Long id;
    private String name;
    private String inn;
    private String ogrn;
    private String address;
    private final LocalDateTime createdAt;

    public Organization(Long id, String name, String inn, String ogrn, String address,
                        LocalDateTime createdAt) {
        this.id = id; this.name = name; this.inn = inn; this.ogrn = ogrn; this.address = address;
        this.createdAt = createdAt == null ? LocalDateTime.now() : createdAt;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getInn() { return inn; }
    public String getOgrn() { return ogrn; }
    public String getAddress() { return address; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setName(String name) { this.name = name; }
    public void setInn(String inn) { this.inn = inn; }
    public void setOgrn(String ogrn) { this.ogrn = ogrn; }
    public void setAddress(String address) { this.address = address; }
}
