package docuflow.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Результат извлечения реквизитов из распознанного текста документа. */
public class DocumentData {
    private final Long id;
    private String number;
    private LocalDate date;
    private String sellerName;
    private String sellerInn;
    private String buyerInn;
    private String buyerName;
    private BigDecimal amount;
    private BigDecimal vat;
    private String rawOcr;
    private Double confidence;
    private final LocalDateTime createdAt;
    private final Long documentId;

    public DocumentData(Long id, String number, LocalDate date, String sellerName, String sellerInn,
                        String buyerInn, String buyerName, BigDecimal amount, BigDecimal vat,
                        String rawOcr, Double confidence, LocalDateTime createdAt, Long documentId) {
        this.id = id; this.number = number; this.date = date; this.sellerName = sellerName;
        this.sellerInn = sellerInn; this.buyerInn = buyerInn; this.buyerName = buyerName;
        this.amount = amount; this.vat = vat; this.rawOcr = rawOcr; this.confidence = confidence;
        this.createdAt = createdAt == null ? LocalDateTime.now() : createdAt; this.documentId = documentId;
    }
    public Long getId() { return id; }
    public String getNumber() { return number; }
    public LocalDate getDate() { return date; }
    public String getSellerName() { return sellerName; }
    public String getSellerInn() { return sellerInn; }
    public String getBuyerInn() { return buyerInn; }
    public String getBuyerName() { return buyerName; }
    public BigDecimal getAmount() { return amount; }
    public BigDecimal getVat() { return vat; }
    public String getRawOcr() { return rawOcr; }
    public Double getConfidence() { return confidence; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Long getDocumentId() { return documentId; }

    public static DocumentData fromText(String text) {
        String number = find(text, "№\\s*([\\w/-]+)");
        String dateText = find(text, "\\b(\\d{2}\\.\\d{2}\\.\\d{4})\\b");
        String amountText = find(text, "(?iu)(?:сумма|итого)\\s*[:-]?\\s*(\\d+(?:[.,]\\d{2})?)");
        LocalDate date = null;
        if (dateText != null) {
            try { date = LocalDate.parse(dateText, DateTimeFormatter.ofPattern("dd.MM.yyyy")); }
            catch (DateTimeParseException ignored) { /* Некорректная дата остаётся неопределённой. */ }
        }
        BigDecimal amount = amountText == null ? null : new BigDecimal(amountText.replace(',', '.'));
        return new DocumentData(null, number, date, null, null, null, null, amount, null,
                text, null, LocalDateTime.now(), null);
    }
    private static String find(String text, String regex) {
        Matcher matcher = Pattern.compile(regex).matcher(text == null ? "" : text);
        return matcher.find() ? matcher.group(1) : null;
    }
}
