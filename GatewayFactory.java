public class GatewayFactory {
    public PaymentGateway createGateway(GatewayType gatewayType) {
        if (gatewayType == null) {
            throw new IllegalArgumentException("Gateway type must not be null");
        }

        switch (gatewayType) {
            case PAYTM:
                return new PaytmGateway(new PaytmBankingSystem());
            case RAZORPAY:
                return new RazorpayGateway(new RazorPayBankingSystem());
            default:
                throw new IllegalArgumentException("Invalid gateway type: " + gatewayType);
        }
    }
}