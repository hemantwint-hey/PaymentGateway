public class RazorpayGateway implements PaymentGateway {
    public RazorpayGateway(IBankingSystem ibankingsystem, PaymentRequest paymentRequest) {
        super(ibankingsystem, paymentRequest);
    }

    @Override
    private void initiate(PaymentRequest paymentRequest) {
        // Implementation for initiating payment with Razorpay
        
    }

    @Override
    private void validate(PaymentRequest paymentRequest) {
        // Implementation for validating payment request with Razorpay
    }

    @Override
    private void confirm(PaymentRequest paymentRequest) {
        // Implementation for confirming payment with Razorpay
    }
}