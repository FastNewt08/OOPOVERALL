package A16ExceptionHandling;

import java.util.Scanner;

interface Payment{
    void pay (double amount) throws InvalidAmountException;
}
class InvalidAmountException extends Exception{
    public InvalidAmountException(String message) {
        super(message);
    }
}
class GCashPayment implements Payment{

    @Override
    public void pay(double amount) throws InvalidAmountException {
        if (amount <= 0){
            throw new InvalidAmountException("Amount must be greater than zero.");
        } else {
            System.out.println("Payment of PHP " + amount+ " processed via GCash.");
        }
    }
}
class PayMayaPayment implements Payment{

    @Override
    public void pay(double amount) throws InvalidAmountException {
        if (amount <= 0){
            throw new InvalidAmountException("Invalid amount for PayMaya transaction.");
        } else {
            System.out.println("Payment of PHP " + amount+ " processed via PayMaya.");
        }
    }
}
public class PaymentMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Choose payment method (1. GCash, 2. PayMaya): ");
        int choice = sc.nextInt(); sc.nextLine();
        System.out.print("Enter amount to pay: ");
        double amount = sc.nextDouble();

        Payment payment;

        if (choice == 1){
            payment = new GCashPayment();
        } else if (choice == 2){
            payment = new PayMayaPayment();
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        try{
            payment.pay(amount);
        } catch (InvalidAmountException e) {
            System.out.println("Payment failed: " + e.getMessage());
        }
    }
}
