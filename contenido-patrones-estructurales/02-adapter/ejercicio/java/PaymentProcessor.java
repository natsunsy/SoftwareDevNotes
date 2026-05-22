public interface PaymentProcessor {

    void makePayment(double amount, CardDetails cardDetails);
}
