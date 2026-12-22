public class PaymentController {
    private IBankingSystem bankingSystem;

    public PaymentController(GatewayType gatewayType) {
        switch (gatewayType) {
            case PAYTM:
                bankingSystem = new PaytmBankingSystem();
                break;
            case PHONEPE:
                bankingSystem = new PhonePeBankingSystem();
                break;
            case GOOGLE_PAY:
                bankingSystem = new GooglePayBankingSystem();
                break;
            default:
                throw new IllegalArgumentException("Unsupported gateway type");
        }
    }

    public void processPayment(PaymentRequest paymentRequest) {
        bankingSystem.processPayment(paymentRequest);
    }
}