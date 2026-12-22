public class PaytmGateway implements PaymentGateway {
    public PaytmGateway(IBankingSystem ibankingsystem, PaymentRequest paymentRequest) {
        super(ibankingsystem, paymentRequest);
    }

    @Override
    private void initiate(PaymentRequest paymentRequest) {
        // Implementation for initiating payment with Paytm
        
    }

    @Override
    private void validate(PaymentRequest paymentRequest) {
        // Implementation for validating payment request with Paytm
    }

    @Override
    private void confirm(PaymentRequest paymentRequest) {
        // Implementation for confirming payment with Paytm
    }
}