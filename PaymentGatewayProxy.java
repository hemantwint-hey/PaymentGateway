import java.util.Objects;

public class PaymentGatewayProxy implements PaymentGateway {
    private final PaymentGateway paymentGateway;

    public PaymentGatewayProxy(PaymentGateway paymentGateway) {
        this.paymentGateway =
                Objects.requireNonNull(paymentGateway, "paymentGateway must not be null");
    }

    @Override
    public void processPayment(PaymentRequest paymentRequest) {
        System.out.println("Starting payment");
        paymentGateway.processPayment(paymentRequest);
        System.out.println("Payment completed successfully");
    }
}