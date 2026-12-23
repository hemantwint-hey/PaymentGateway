import java.util.Objects;

public class RazorpayGateway implements PaymentGateway {
    private final IBankingSystem bankingSystem;

    public RazorpayGateway(IBankingSystem bankingSystem) {
        this.bankingSystem = Objects.requireNonNull(bankingSystem, "bankingSystem must not be null");
    }

    @Override
    public void processPayment(PaymentRequest paymentRequest) {
        Objects.requireNonNull(paymentRequest, "paymentRequest must not be null");
        validate(paymentRequest);
        initiate(paymentRequest);
        confirm(paymentRequest);
    }

    private void validate(PaymentRequest paymentRequest) {
        System.out.println("Validating payment request for Razorpay");
    }

    private void initiate(PaymentRequest paymentRequest) {
        System.out.println("Initiating payment with Razorpay");
        bankingSystem.processPayment(paymentRequest);
    }

    private void confirm(PaymentRequest paymentRequest) {
        System.out.println("Confirming payment for Razorpay");
    }
}