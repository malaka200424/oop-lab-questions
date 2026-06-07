package question02;

public class ProductBillTest {

    public static void main(String[] args) {

        // NumberFormatException occurs because "two" cannot be converted into an integer
        ProductBill bill = new ProductBill("1500.00", "two");

        try {
            double total = bill.calculateTotal();
            System.out.println("Total: " + total);
        } catch (NumberFormatException e) {
            System.out.println("Error: Price and quantity must be valid numbers.");
        } finally {
            System.out.println("Product bill calculation completed.");
        }

        System.out.println("Program continues...");
    }
}