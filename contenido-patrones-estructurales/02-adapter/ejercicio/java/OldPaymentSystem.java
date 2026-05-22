public class OldPaymentSystem {

    public void processCheck(String cardNumber, String expiryDate, double amount) {
        System.out.println("Processing payment of $" + amount +
                           " with card: " + cardNumber);
        System.out.println("Expiry: " + expiryDate);
        System.out.println("[OldPaymentSystem] Transaction completed via check processing.");
    }
}
