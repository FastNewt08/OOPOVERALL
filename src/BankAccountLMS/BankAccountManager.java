package BankAccountLMS;

class BankAccount{
    private String ownerName;
    private String accountNumber;
    private double balance;
    private static int totalAccounts = 0;

    public BankAccount(String ownerName, String accountNumber, double initialBalance) {
        this.ownerName = ownerName;
        this.accountNumber = accountNumber;
        if (initialBalance < 0){
            this.balance = 0.0;
        } else {
            this.balance = initialBalance;
        }
        totalAccounts++;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public void deposit (double amount){
        if (amount > 0){
            balance += amount;
            System.out.println(getOwnerName() + "'s balance after depositing: " + getBalance());
        } else {
            System.out.println("Invalid Amount.");
        }
    }
    public boolean withdraw (double amount){
        if (getBalance() > amount){
            balance -= amount;
            System.out.println(getOwnerName() + "'s balance after withdrawing: " + getBalance());
            return true;
        }
        System.out.println("Insufficient Balance.");
        return false;
    }
}
public class BankAccountManager {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("Arel", "11011", 20000);
        BankAccount b2 = new BankAccount("Kish", "11021", 1500);
        BankAccount b3 = new BankAccount("Winter", "11031", 19000);

        b1.deposit(5000);
        b3.withdraw(9000);
        b2.withdraw(2000);
        System.out.println(b2.getBalance());

        System.out.println("Total Number of accounts: " + BankAccount.getTotalAccounts());
    }
}
/*
Arel 's balance after depositing: 25000.0
Winter 's balance after withdrawing: 10000.0
Insufficient Balance.
1500.0
Total Number of accounts: 3
 */
