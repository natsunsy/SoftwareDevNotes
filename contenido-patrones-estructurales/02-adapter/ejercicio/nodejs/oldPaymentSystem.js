class OldPaymentSystem {

    processCheck(cardNumber, expiryDate, amount) {
        console.log(`Processing payment of $${amount} with card: ${cardNumber}`);
        console.log(`Expiry: ${expiryDate}`);
        console.log('[OldPaymentSystem] Transaction completed via check processing.');
    }
}

module.exports = OldPaymentSystem;
