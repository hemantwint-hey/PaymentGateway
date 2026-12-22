public class GatewayFactory {
    public static PaymentGateway createGateway(GatewayType gatewayType, IBankingSystem ibankingsystem, PaymentRequest paymentRequest) {
        switch (gatewayType) {
            case PAYTM:
                return new PaytmGateway(ibankingsystem, paymentRequest);
            case PHONEPE:
                return new PhonePeGateway(ibankingsystem, paymentRequest);
            case GOOGLE_PAY:
                return new GooglePayGateway(ibankingsystem, paymentRequest);
            default:
                throw new IllegalArgumentException("Invalid gateway type: " + gatewayType);
        }
    }
}