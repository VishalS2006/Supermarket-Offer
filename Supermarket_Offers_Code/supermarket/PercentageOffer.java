package supermarket;

public class PercentageOffer implements Offer {
    private int percentage;

    public PercentageOffer(int percentage) {
        this.percentage = percentage;
    }

    @Override
    public double calculateDiscount(ShoppingBill bill) throws InvalidOfferException {
        if (percentage < 1 || percentage > 100) {
            throw new InvalidOfferException("Invalid percentage");
        }
        return bill.calculateTotal() * percentage / 100;
    }
}
