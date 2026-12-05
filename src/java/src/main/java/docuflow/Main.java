package docuflow;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import docuflow.document.DocumentCompletenessStrategy;
import docuflow.document.SetBasedDocumentCompleteness;
import docuflow.model.AccountantClient;
import docuflow.model.AccountantUser;
import docuflow.model.Document;
import docuflow.model.DocumentData;
import docuflow.model.ManagerUser;
import docuflow.model.Operation;
import docuflow.model.Organization;
import docuflow.model.RequiredDocument;
import docuflow.rules.DocumentTypeRule;
import docuflow.rules.FallbackDocumentTypeRule;
import docuflow.rules.KeywordDocumentTypeRule;

import java.io.File;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Точка входа. Сохраняет формат запуска, описанный в README.md. */
public class Main {

    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        String inputPath = args.length > 0 ? args[0] : "../test_data.json";
        JsonNode root = mapper.readTree(new File(inputPath));

        // Создание объектов организаций из входных данных.
        List<Organization> organizations = new ArrayList<>();
        for (JsonNode node : root.path("organizations")) {
            organizations.add(new Organization(
                    node.path("id").asLong(),
                    node.path("name").asText(),
                    node.path("inn").asText(null),
                    node.path("ogrn").asText(null),
                    node.path("address").asText(null),
                    LocalDateTime.now()
            ));
        }

        // Подготовка правил определения типа документа.
        List<DocumentTypeRule> documentTypeRules = List.of(
                new KeywordDocumentTypeRule("счёт", List.of("счёт", "счет", "invoice")),
                new KeywordDocumentTypeRule("акт", List.of("акт", "приёмки", "приемки")),
                new FallbackDocumentTypeRule()
        );

        List<String> requiredDocumentTypes = new ArrayList<>();
        List<RequiredDocument> requiredDocuments = new ArrayList<>();
        long requiredId = 1;
        for (JsonNode node : root.path("required_documents")) {
            String type = node.asText();
            requiredDocumentTypes.add(type);
            requiredDocuments.add(new RequiredDocument(requiredId++, type, true, null));
        }

        List<String> uploadedDocumentTypes = new ArrayList<>();
        List<Document> uploadedDocuments = new ArrayList<>();
        long generatedDocumentId = 1;
        for (JsonNode node : root.path("uploaded_documents")) {
            String type = null;
            JsonNode typeNode = node.path("document_type");
            if (!typeNode.isMissingNode() && !typeNode.isNull()) {
                type = typeNode.asText();
            }

            String fileName = node.path("file_name").asText(null);
            Document document = new Document(
                    node.path("id").asLong(generatedDocumentId++),
                    type,
                    "UPLOADED",
                    null,
                    fileName,
                    null,
                    null,
                    null,
                    null,
                    LocalDateTime.now(),
                    null
            );
            if (type == null) {
                String sampleText = root.path("sample_document_text").asText("");
                document.setDocumentType(document.determineDocumentType(sampleText, documentTypeRules));
            }
            uploadedDocuments.add(document);
            if (document.getDocumentType() != null) {
                uploadedDocumentTypes.add(document.getDocumentType());
            }
        }

        // Первый алгоритм: поиск отсутствующих типов документов.
        DocumentCompletenessStrategy strategy = new SetBasedDocumentCompleteness();
        List<String> missingDocuments = strategy.findMissingDocuments(
                requiredDocumentTypes, uploadedDocumentTypes);

        // Объект операции хранит состояние комплектности на уровне предметной модели.
        Operation operation = new Operation(
                1L, null, "Проверка комплектности", null, null,
                "NEW", null, LocalDateTime.now(), null,
                organizations.isEmpty() ? null : organizations.get(0).getId(), null, null
        );
        List<String> operationMissingDocuments = operation.checkCompleteness(
                requiredDocuments, uploadedDocuments);
        if (!missingDocuments.equals(operationMissingDocuments)) {
            throw new IllegalStateException("Результаты проверки комплектности не совпадают");
        }
        System.out.println("Missing documents: " + missingDocuments);

        // Извлечение реквизитов выполняется на объекте документа и не меняет вывод программы.
        String sampleText = root.path("sample_document_text").asText("");
        if (!sampleText.isBlank() && !uploadedDocuments.isEmpty()) {
            DocumentData extractedData = uploadedDocuments.get(0).extractDocumentData(sampleText);
        }

        // Второй алгоритм: выбор бухгалтера с минимальной нагрузкой.
        List<AccountantUser> accountants = new ArrayList<>();
        for (JsonNode node : root.path("accountants")) {
            accountants.add(new AccountantUser(
                    node.path("id").asLong(),
                    node.path("full_name").asText(),
                    node.path("email").asText(null),
                    node.path("phone").asText(null),
                    null,
                    LocalDateTime.now()
            ));
        }

        List<AccountantClient> assignments = new ArrayList<>();
        for (JsonNode node : root.path("accountant_clients")) {
            assignments.add(new AccountantClient(
                    node.path("id").asLong(),
                    node.path("accountant_id").asLong(),
                    node.path("organization_id").asLong()
            ));
        }

        ManagerUser manager = new ManagerUser(
                0L, "Менеджер", null, null, null, LocalDateTime.now());
        AccountantUser selectedAccountant = manager.chooseAccountant(accountants, assignments);
        String accountantName = selectedAccountant == null
                ? "None"
                : selectedAccountant.getFullName();
        System.out.println("Accountant with the smallest workload: " + accountantName);
    }
}
