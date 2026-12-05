package docuflow.model;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Пользователь с ролью руководителя, распределяющий организации между бухгалтерами. */
public class ManagerUser extends User {
    public ManagerUser(Long id, String fullName, String email, String phone,
                       String passwordHash, LocalDateTime createdAt) {
        super(id, "MANAGER", fullName, email, phone, passwordHash, createdAt);
    }

    @Override public String getRoleName() { return "Руководитель"; }

    public Map<Long, Integer> calculateAccountantsLoad(
            List<AccountantUser> accountants, List<AccountantClient> assignments) {
        Map<Long, Integer> loads = new LinkedHashMap<>();
        if (accountants == null) return loads;
        for (AccountantUser accountant : accountants) {
            loads.put(accountant.getId(), accountant.calculateLoad(assignments));
        }
        return loads;
    }

    public AccountantUser chooseAccountant(
            List<AccountantUser> accountants, List<AccountantClient> assignments) {
        if (accountants == null || accountants.isEmpty()) return null;
        Map<Long, Integer> loads = calculateAccountantsLoad(accountants, assignments);
        AccountantUser selected = null;
        int minimumLoad = Integer.MAX_VALUE;
        for (AccountantUser accountant : accountants) {
            int load = loads.get(accountant.getId());
            if (load < minimumLoad) {
                minimumLoad = load;
                selected = accountant;
            }
        }
        return selected;
    }
}
