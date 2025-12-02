package BookLibraryLMS;

public class LibraryMember {
    private String name;
    private String memberId;
    private Book borrewedBook;

    public LibraryMember(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
        borrewedBook = null;
    }

    public String getName() {
        return name;
    }

    public String getMemberId() {
        return memberId;
    }

    public Book getBorrewedBook() {
        return borrewedBook;
    }

    public void borrowBook (Book book){
        if (borrewedBook != null){ //If the member already has a book
            System.out.println("You already have a book: " + borrewedBook.getTitle());
        } else if (book.isBorrowed()){
            System.out.println(book.getTitle() + " is currently unavailable.");
        } else {
            this.borrewedBook = book;
            book.setBorrowed(true);
            System.out.println(getName() + " borrowed " + borrewedBook.getTitle());
        }
    }

    public void returnBook(){
        if (borrewedBook == null){
            System.out.println("No book to return.");
        } else {
            borrewedBook.setBorrowed(false);
            System.out.println(getName() + " returned " + borrewedBook.getTitle());
            borrewedBook = null;
        }
    }
    public void displayStatus(){
        System.out.println("Member: " + getName() + " (ID: " + getMemberId() + ")");
        System.out.println("Current Book: ");
        borrewedBook.displayInfo();
    }
}
