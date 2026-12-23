import java.util.Objects;

public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService =
                Objects.requireNonNull(paymentService, "paymentService must not be null");
    }

    public void handlePayment(GatewayType gatewayType, PaymentRequest paymentRequest) {
        paymentService.processPayment(gatewayType, paymentRequest);
    }
}