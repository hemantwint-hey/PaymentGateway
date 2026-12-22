private interface PaymentGateway {
    IBankingSystem ibankingsystem;
    PaymentRequest paymentRequest;
    PaymentGateway(IbankingSystem ibankingsystem, PaymentRequest paymentRequest) {
        this.ibankingsystem = ibankingsystem;
        this.paymentRequest = paymentRequest;
    }
    public final void processPayment(PaymentRequest paymentRequest) {
        validate(paymentRequest)
        initiate(paymentRequest)
        confirm(paymentRequest)

    }
    private void initiate(PaymentRequest paymentRequest)
    private void validate(PaymentRequest paymentRequest)
    private void confirm(PaymentRequest paymentRequest)
}