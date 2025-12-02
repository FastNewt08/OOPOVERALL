package A16ExceptionHandling;

import java.util.Scanner;

interface Transaction{
    void deposit (double amount) throws Exception;
    void withdraw (double amount) throws Exception;
    double getBalance();
}
class BankAccount implements Transaction{
    private String accountName;
    private double balance;

    public BankAccount(String accountName) {
        this.accountName = accountName;
        this.balance = 0;
    }

    @Override
    public void deposit(double amount) throws Exception {
        if (amount <= 0){
            throw new Exception("Deposit must be positive!");
        }
        balance += amount;
    }

    @Override
    public void withdraw(double amount) throws Exception {
        if (amount <= 0){
            throw new Exception("Withdraw must be positive!");
        }
        if (amount > balance){
            throw new Exception("Insufficient funds!");
        }
        balance -= amount;
    }

    @Override
    public double getBalance() {
        return balance;
    }
}
public class BankAccountMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Account Name: ");
            String name = sc.nextLine();

            BankAccount acc = new BankAccount(name);

            System.out.print("Deposit or Withdraw?: ");
            String choice = sc.nextLine().toUpperCase();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            if (choice.equalsIgnoreCase("Deposit")) {
                acc.deposit(amount);
            } else if (choice.equalsIgnoreCase("Withdraw")) {
                acc.withdraw(amount);
            } else{
                System.out.println("Invalid choice.");
                return;
            }
            System.out.println("Final Balance: " + acc.getBalance());

        } catch (NumberFormatException e){
            System.out.println("Invalid number entered!");
        } catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
