package docuflow.repository;

import docuflow.config.DatabaseConnection;
import docuflow.model.AccountantClient;
import docuflow.model.AccountantUser;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class AccountantRepository {

    public List<AccountantUser> findAllAccountants() throws SQLException {
        String sql = """
                SELECT id, full_name, email, phone, created_at
                FROM users
                WHERE role = ?
                ORDER BY id
                """;

        List<AccountantUser> accountants = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, "ACCOUNTANT");

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Timestamp createdAt = resultSet.getTimestamp("created_at");

                    accountants.add(new AccountantUser(
                            resultSet.getLong("id"),
                            resultSet.getString("full_name"),
                            resultSet.getString("email"),
                            resultSet.getString("phone"),
                            null,
                            createdAt == null ? null : createdAt.toLocalDateTime()
                    ));
                }
            }
        }

        return accountants;
    }

    public List<AccountantClient> findAllAssignments() throws SQLException {
        String sql = """
                SELECT id, accountant_id, organization_id
                FROM accountant_clients
                ORDER BY id
                """;

        List<AccountantClient> assignments = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                assignments.add(new AccountantClient(
                        resultSet.getLong("id"),
                        resultSet.getLong("accountant_id"),
                        resultSet.getLong("organization_id")
                ));
            }
        }

        return assignments;
    }
}