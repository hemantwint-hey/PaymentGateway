public class PaymentService {
    private IBankingSystem bankingSystem;

    public PaymentService(GatewayType gatewayType) {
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