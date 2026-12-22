public class RazorPayBankingSystem implements IBankingSystem {
    @Override
    public void processPayment(PaymentRequest paymentRequest) {
        System.out.println("Processing payment through RazorPay");
    }
}