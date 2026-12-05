package docuflow.model;

/** Связь бухгалтера с обслуживаемой организацией. */
public class AccountantClient {
    private final Long id;
    private final Long accountantId;
    private final Long organizationId;

    public AccountantClient(Long id, Long accountantId, Long organizationId) {
        this.id = id; this.accountantId = accountantId; this.organizationId = organizationId;
    }
    public Long getId() { return id; }
    public Long getAccountantId() { return accountantId; }
    public Long getOrganizationId() { return organizationId; }
}
