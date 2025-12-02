package BookByFaith;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Book{
    private String title;
    private String author;
    private String isbn;

    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public String getIsbn() {
        return isbn;
    }
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }
    public String getCategory(){
        return "General";
    }
    @Override
    public String toString(){
        return "Title: " + getAuthor() + "\nAuthor: " + getAuthor() +
                "\n ISBN: " + getIsbn() +
                "\n Category: " +getCategory();
    }
}
class Fiction extends Book{
    private String genre;

    public String getGenre() {
        return genre;
    }
    public Fiction(String title, String author, String isbn, String genre) {
        super(title, author, isbn);
        this.genre = genre;
    }
    @Override
    public String getCategory(){
        return "Fiction (" + genre + ")";
    }
    @Override
    public String toString() {
        return super.toString() + "\n Genre: " + getGenre();
    }
}
class NonFiction extends Book{

    private String subject;

    public String getSubject() {
        return subject;
    }
    public NonFiction(String title, String author, String isbn, String subject) {
        super(title, author, isbn);
        this.subject = subject;
    }
    @Override
    public String getCategory(){
        return "Non-Fiction (" + subject + ")";
    }
    @Override
    public String toString() {
        return super.toString() + "\n Subject: " + getSubject();
    }
}
public class LibrarySystem {
    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addFictionBook(){
        System.out.println("---For Fiction Book---");
        System.out.println("Enter Title: ");
        String title = sc.nextLine();
        System.out.println("Enter Author: ");
        String author = sc.nextLine();
        System.out.println("Enter ISBN: ");
        String isbn = sc.nextLine();
        System.out.println("Enter Genre: ");
        String genre = sc.nextLine();

        Fiction fiction = new Fiction(title, author, isbn, genre);
        books.add(fiction);
    }
    public static void addNonFictionBook(){
        System.out.println("---For Fiction Book---");
        System.out.println("Enter Title: ");
        String title = sc.nextLine();
        System.out.println("Enter Author: ");
        String author = sc.nextLine();
        System.out.println("Enter ISBN: ");
        String isbn = sc.nextLine();
        System.out.println("Enter Genre: ");
        String subject = sc.nextLine();

        NonFiction nonFiction = new NonFiction(title, author, isbn, subject);
        books.add(nonFiction);
    }
    public static void displayAllBooks(){
        if (books.isEmpty()){
            System.out.println("Empty list.");
            return;
        }
        System.out.println("=== Book List ===");
        for (Book book : books){
            System.out.println(book.toString());
        }
    }
    public static void sortBooks(){
        if (books.isEmpty()){
            System.out.println("Empty list.");
            return;
        }
        books.sort(Comparator.comparing(Book::getTitle));
        displayAllBooks();
    }
    public static void removeBook(){
        if (books.isEmpty()){
            System.out.println("Empty list.");
            return;
        }
        System.out.println("Enter Book title to remove: ");
        String title = sc.nextLine();
        boolean found = false;

        for (Book book : books){
            if (book.getTitle().equalsIgnoreCase(title)){
                books.remove(book);
                found = true;
            }
        }
        if (!found){
            System.out.println("No book removed.");
        }
    }
    public static void displayMenu(){
        System.out.println("=== Library System ===");
        System.out.println("1. Add Fictional Book");
        System.out.println("2. Add Non-Fictional Book");
        System.out.println("3. Display All Books");
        System.out.println("4. Sort All Books");
        System.out.println("5. Remove Books");
        System.out.println("6. Exit");
        System.out.println("Enter Choice: ");
    }
    public static void main(String[] args) {
        int choice;

        do {
            displayMenu();
            choice = sc.nextInt(); sc.nextLine();
            switch (choice){
                case 1:
                    addFictionBook();
                    break;
                case 2:
                    addNonFictionBook();
                    break;
                case 3:
                    displayAllBooks();
                    break;
                case 4:
                    sortBooks();
                    break;
                case 5:
                    removeBook();
                    break;
            }
        } while ((!(choice == 6)));
        System.out.println("Exiting...");
    }
}
