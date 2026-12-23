import java.util.Objects;

public class PaymentService {
    private final GatewayFactory gatewayFactory;

    public PaymentService(GatewayFactory gatewayFactory) {
        this.gatewayFactory = Objects.requireNonNull(gatewayFactory, "gatewayFactory must not be null");
    }

    public void processPayment(GatewayType gatewayType, PaymentRequest paymentRequest) {
        PaymentGateway gateway = gatewayFactory.createGateway(gatewayType);
        PaymentGatewayProxy proxy = new PaymentGatewayProxy(gateway);
        proxy.processPayment(paymentRequest);
    }
}