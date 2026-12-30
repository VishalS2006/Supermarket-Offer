package supermarket;

public class BuyOneGetOneOffer implements Offer {
    private String productName;

    public BuyOneGetOneOffer(String productName) {
        this.productName = productName;
    }

    @Override
    public double calculateDiscount(ShoppingBill bill) {
        Product product = bill.findProduct(productName);
        if (product == null) {
            return 0;
        }
        int freeQuantity = product.getQuantity() / 2;
        return freeQuantity * product.getUnitPrice();
    }
}
