package CHAPTER5;

import javax.swing.*;

interface Borrowable{
    public double calculateFee();
    public String getTitle();
    public boolean isAvailable();
}
abstract class LibraryItem implements Borrowable{
    private String title;
    private String itemID;
    private boolean available;

    public LibraryItem(String title, String itemID) {
        this.title = title;
        this.itemID = itemID;
        this.available = true;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }
    public abstract double calculateFee();
}
class Book extends LibraryItem{
    private int pages;

    public Book(String title, String itemID, int pages) {
        super(title, itemID);
        this.pages = pages;
    }

    @Override
    public double calculateFee() {
        return 15 + ((double) pages / 50) * 2;
    }
}
class Magazine extends LibraryItem{
    private int pages;

    public Magazine(String title, String itemID, int pages) {
        super(title, itemID);
        this.pages = pages;
    }

    @Override
    public double calculateFee() {
        return 10 + ((double) pages /30) * 1;
    }
}
class DVD extends LibraryItem{
    private double durationHours;

    public DVD(String title, String itemID, double durationHours) {
        super(title, itemID);
        this.durationHours = durationHours;
    }

    @Override
    public double calculateFee() {
        return 25 + (durationHours * 3);
    }
}
public class TestLibrary {
    public static void main(String[] args) {

        String title = JOptionPane.showInputDialog("Enter Item Name:");
        String id = JOptionPane.showInputDialog("Enter Item ID:");

        String[] options = {"Book", "Magazine", "DVD"};
        int choice = JOptionPane.showOptionDialog(null,
                "Select the type of Item",
                "Library Item",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options, options[0]
        );

        LibraryItem item = null;

        if (choice == 0) {
            int pagesB = Integer.parseInt(JOptionPane.showInputDialog("Enter number of pages:"));
            item = new Book(title, id, pagesB);
        } else if (choice == 1) {
            int pagesM = Integer.parseInt(JOptionPane.showInputDialog("Enter number of pages:"));
            item = new Magazine(title, id, pagesM);
        } else {
            double hours = Double.parseDouble(JOptionPane.showInputDialog("Enter duration (hours):"));
            item = new DVD(title, id, hours);
        }

        double fee = item.calculateFee();

        JOptionPane.showMessageDialog(null,
                "Item: " + item.getTitle() +
                "\nBorrowing Fee: " + fee);

        System.out.println("Item: " + item.getTitle());
        System.out.printf("Borrowing Fee: %.2f%n" , fee);
    }
}
