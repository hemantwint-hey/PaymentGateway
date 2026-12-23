import java.math.BigDecimal;
import java.util.Objects;

public class PaymentRequest {
    private final String sender;
    private final String receiver;
    private final BigDecimal amount;
    private final String currency;

    public PaymentRequest(
            String sender,
            String receiver,
            BigDecimal amount,
            String currency) {
        this.sender = Objects.requireNonNull(sender, "sender must not be null");
        this.receiver = Objects.requireNonNull(receiver, "receiver must not be null");
        this.amount = Objects.requireNonNull(amount, "amount must not be null");
        this.currency = Objects.requireNonNull(currency, "currency must not be null");

        if (sender.trim().isEmpty()) {
            throw new IllegalArgumentException("sender must not be blank");
        }
        if (receiver.trim().isEmpty()) {
            throw new IllegalArgumentException("receiver must not be blank");
        }
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be greater than zero");
        }
        if (currency.trim().isEmpty()) {
            throw new IllegalArgumentException("currency must not be blank");
        }
    }

    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }
}