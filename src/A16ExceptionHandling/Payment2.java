package A16ExceptionHandling;

import java.util.Scanner;

interface Payable{
    double calculateTotal(double price, int qty);
    void processPayment(double amountPaid) throws PaymentException;

}
class PaymentException extends Exception{
    public PaymentException(String message) {
        super(message);
    }
}
class Order implements Payable{
    private String itemName;
    private double price;
    private int quantity;
    private double total;

    public Order(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
        this.total = calculateTotal(price, quantity);
    }

    @Override
    public double calculateTotal(double price, int qty) {
        return price *  qty;
    }

    @Override
    public void processPayment(double amountPaid) throws PaymentException {
        if (amountPaid <= 0){
            throw new PaymentException("Invalid payment amount!");
        }
        if (amountPaid < total){
            throw new PaymentException("Insufficient payment!");
        }
        double change = amountPaid - total;
        System.out.println("Payment accepted.");
        System.out.println("Change: " + change);
    }

    public double getTotal() {
        return total;
    }

    public String getItemName() {
        return itemName;
    }
}
public class Payment2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Item Name: ");
            String item = sc.nextLine();
            while (item.isEmpty()) {
                System.out.print("Item name cannot be empty. Enter Item Name: ");
                item = sc.nextLine();
            }

            double price = 0;
            while (true) {
                System.out.print("Enter Price: ");
                price = sc.nextDouble();
                try {
                    if (price <= 0) {
                        System.out.println("Price must be greater than 0. Try again.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid price. Enter a numeric value (e.g., 150.50).");
                }
            }

            int qty = 0;
            while (true) {
                System.out.print("Enter Quantity: ");
                qty = sc.nextInt();
                try {
                    if (qty <= 0) {
                        System.out.println("Quantity must be at least 1. Try again.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid quantity. Enter a whole number (e.g., 2).");
                }
            }

            Order order = new Order(item, price, qty);
            System.out.printf("\nItem: %s%nTotal to Pay: %.2f%n", order.getItemName(), order.getTotal());

            double payment = 0;
            while (true) {
                System.out.print("Enter Payment Amount: ");
                payment = sc.nextInt();
                try {
                    // try processing payment; will throw PaymentException if invalid/insufficient
                    order.processPayment(payment);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number. Enter a numeric value for payment (e.g., 500).");
                } catch (PaymentException e) {
                    System.out.println("Payment Error: " + e.getMessage());
                    // Optionally allow retry by continuing loop
                }
            }

            System.out.println("\nThank you for your purchase!");

        } finally {
            sc.close();
        }
    }
}