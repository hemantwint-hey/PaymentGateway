public interface PaymentGateway {
    void processPayment(PaymentRequest paymentRequest);
}