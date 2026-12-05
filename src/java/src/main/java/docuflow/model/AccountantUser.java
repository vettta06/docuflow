package docuflow.model;

import java.time.LocalDateTime;
import java.util.List;

/** Пользователь с ролью бухгалтера. */
public class AccountantUser extends User {
    public AccountantUser(Long id, String fullName, String email, String phone,
                          String passwordHash, LocalDateTime createdAt) {
        super(id, "ACCOUNTANT", fullName, email, phone, passwordHash, createdAt);
    }

    @Override public String getRoleName() { return "Бухгалтер"; }

    public void acceptOperation(Operation operation) {
        if (operation == null) throw new IllegalArgumentException("Операция не может быть null");
        operation.setStatus("ACCEPTED");
        operation.setAcceptedAt(LocalDateTime.now());
    }

    public int calculateLoad(List<AccountantClient> assignments) {
        if (assignments == null) return 0;
        int load = 0;
        for (AccountantClient assignment : assignments) {
            if (getId().equals(assignment.getAccountantId())) load++;
        }
        return load;
    }
}
