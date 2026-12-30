package supermarket;

public class SupermarketApp {
    private ShoppingBill bill = new ShoppingBill();

    public static void main(String[] args) {
        SupermarketApp app = new SupermarketApp();
        app.addProducts();
        app.runExamples();
    }

    public void addProducts() {
        bill.addProduct(new Product("Soap", 50, 3));
        bill.addProduct(new Product("Shampoo", 100, 1));
    }

    public void runExamples() {
        displayBill(new PercentageOffer(10));
        displayBill(new FixedAmountOffer(40));
        displayBill(new BuyOneGetOneOffer("Soap"));

        displayBill(new PercentageOffer(150));
        displayBill(new FixedAmountOffer(300));
    }

    public void displayBill(Offer offer) {
        try {
            double total = bill.calculateTotal();
            double discount = offer.calculateDiscount(bill);
            double finalAmount = total - discount;

            System.out.println("Original Amount: " + total);
            System.out.println("Discount: " + discount);
            System.out.println("Final Amount: " + finalAmount);
            System.out.println("--------------------");
        } catch (InvalidOfferException e) {
            System.out.println(e.getMessage());
        }
    }
}
