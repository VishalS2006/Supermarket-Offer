package supermarket;

public class FixedAmountOffer implements Offer {
    private double amount;

    public FixedAmountOffer(double amount) {
        this.amount = amount;
    }

    @Override
    public double calculateDiscount(ShoppingBill bill) throws InvalidOfferException {
        if (amount <= 0 || amount > bill.calculateTotal()) {
            throw new InvalidOfferException("Invalid discount amount");
        }
        return amount;
    }
}
