package docuflow;

import docuflow.document.DocumentCompletenessStrategy;
import docuflow.document.SetBasedDocumentCompleteness;
import docuflow.model.AccountantClient;
import docuflow.model.AccountantUser;
import docuflow.model.ManagerUser;
import docuflow.repository.AccountantRepository;
import docuflow.repository.DocumentRepository;

import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {
        long operationId = args.length > 0
                ? Long.parseLong(args[0])
                : 2L;

        AccountantRepository accountantRepository = new AccountantRepository();
        DocumentRepository documentRepository = new DocumentRepository();

        List<String> requiredDocumentTypes =
                documentRepository.findRequiredDocumentTypes(operationId);

        List<String> uploadedDocumentTypes =
                documentRepository.findUploadedDocumentTypes(operationId);

        DocumentCompletenessStrategy strategy =
                new SetBasedDocumentCompleteness();

        List<String> missingDocuments = strategy.findMissingDocuments(
                requiredDocumentTypes,
                uploadedDocumentTypes
        );

        String completenessStatus = missingDocuments.isEmpty()
                ? "COMPLETE"
                : "INCOMPLETE";

        documentRepository.updateCompletenessStatus(
                operationId,
                completenessStatus
        );

        System.out.println("Operation ID: " + operationId);
        System.out.println("Required documents: " + requiredDocumentTypes);
        System.out.println("Uploaded documents: " + uploadedDocumentTypes);
        System.out.println("Missing documents: " + missingDocuments);
        System.out.println("Completeness status saved: " + completenessStatus);

        List<AccountantUser> accountants =
                accountantRepository.findAllAccountants();

        List<AccountantClient> assignments =
                accountantRepository.findAllAssignments();

        ManagerUser manager = new ManagerUser(
                0L, "Менеджер", null, null, null, null
        );

        AccountantUser selectedAccountant =
                manager.chooseAccountant(accountants, assignments);

        String accountantName = selectedAccountant == null
                ? "None"
                : selectedAccountant.getFullName();

        System.out.println(
                "Accountant with the smallest workload: " + accountantName
        );
    }
}