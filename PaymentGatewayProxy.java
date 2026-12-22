public class PaymentGateway{
    private PaymentGateway paymentGateway;
    public PaymentGateway(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void processPayment(PaymentRequest paymentRequest) {
        System.out.println("Processing payment through ");
        paymentGateway.processPayment(paymentRequest);
        System.out.println("Payment processed successfully.");
    }
}