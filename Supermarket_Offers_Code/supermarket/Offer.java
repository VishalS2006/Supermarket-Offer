package supermarket;

public interface Offer {
    double calculateDiscount(ShoppingBill bill) throws InvalidOfferException;
}
