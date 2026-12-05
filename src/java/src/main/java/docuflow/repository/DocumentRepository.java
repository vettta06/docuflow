package docuflow.repository;

import docuflow.config.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DocumentRepository {

    public List<String> findRequiredDocumentTypes(long operationId)
            throws SQLException {

        String sql = """
                SELECT rd.document_type
                FROM required_documents rd
                JOIN operations o ON o.type_id = rd.operation_type_id
                WHERE o.id = ?
                  AND rd.is_mandatory = TRUE
                ORDER BY rd.id
                """;

        List<String> documentTypes = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, operationId);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    documentTypes.add(resultSet.getString("document_type"));
                }
            }
        }

        return documentTypes;
    }

    public List<String> findUploadedDocumentTypes(long operationId)
            throws SQLException {

        String sql = """
                SELECT d.document_type
                FROM operation_documents od
                JOIN documents d ON d.id = od.document_id
                WHERE od.operation_id = ?
                ORDER BY od.id
                """;

        List<String> documentTypes = new ArrayList<>();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setLong(1, operationId);

            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    documentTypes.add(resultSet.getString("document_type"));
                }
            }
        }

        return documentTypes;
    }

    public void updateCompletenessStatus(long operationId, String newStatus)
            throws SQLException {

        String selectSql = """
                SELECT completeness_status
                FROM operations
                WHERE id = ?
                FOR UPDATE
                """;

        String updateSql = """
                UPDATE operations
                SET completeness_status = ?
                WHERE id = ?
                """;

        String auditSql = """
                INSERT INTO audit_log (
                    user_id,
                    entity_type,
                    entity_id,
                    action,
                    old_value,
                    new_value,
                    created_at
                )
                VALUES (?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)
                """;

        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);

            try {
                String oldStatus;

                try (PreparedStatement statement =
                             connection.prepareStatement(selectSql)) {

                    statement.setLong(1, operationId);

                    try (ResultSet resultSet = statement.executeQuery()) {
                        if (!resultSet.next()) {
                            throw new SQLException(
                                    "Операция не найдена: " + operationId
                            );
                        }

                        oldStatus = resultSet.getString("completeness_status");
                    }
                }

                try (PreparedStatement statement =
                             connection.prepareStatement(updateSql)) {

                    statement.setString(1, newStatus);
                    statement.setLong(2, operationId);
                    statement.executeUpdate();
                }

                try (PreparedStatement statement =
                             connection.prepareStatement(auditSql)) {

                    statement.setNull(1, java.sql.Types.BIGINT);
                    statement.setString(2, "OPERATION");
                    statement.setLong(3, operationId);
                    statement.setString(4, "COMPLETENESS_STATUS_CHANGED");
                    statement.setString(5, oldStatus);
                    statement.setString(6, newStatus);
                    statement.executeUpdate();
                }

                connection.commit();

            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        }
    }
}