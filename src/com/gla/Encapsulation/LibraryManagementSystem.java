// Interface Reservable
interface Reservable {
    void reserveItem(String borrowerName);
    boolean checkAvailability();
}

// Abstract Class LibraryItem
abstract class LibraryItem implements Reservable {
    private int itemId;
    private String title;
    private String author;
    private boolean isReserved;
    private String borrowerName;

    public LibraryItem(int itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
        this.isReserved = false;
    }

    public abstract int getLoanDuration();

    public void getItemDetails() {
        System.out.println("ID: " + itemId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    @Override
    public void reserveItem(String borrowerName) {
        if (!isReserved) {
            this.isReserved = true;
            this.borrowerName = borrowerName;
            System.out.println(title + " reserved by " + borrowerName);
        } else {
            System.out.println(title + " is already reserved.");
        }
    }

    @Override
    public boolean checkAvailability() {
        return !isReserved;
    }

    public String getBorrowerName() {
        return borrowerName;
    }
}

// Book Class
class Book extends LibraryItem {
    public Book(int itemId, String title, String author) {
        super(itemId, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 14;
    }
}

// Magazine Class
class Magazine extends LibraryItem {
    public Magazine(int itemId, String title, String author) {
        super(itemId, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 7;
    }
}

// DVD Class
class DVD extends LibraryItem {
    public DVD(int itemId, String title, String author) {
        super(itemId, title, author);
    }

    @Override
    public int getLoanDuration() {
        return 3;
    }
}

// Main Class
public class LibraryManagementSystem {
    public static void main(String[] args) {

        LibraryItem item1 = new Book(1, "Java Programming", "James Gosling");
        LibraryItem item2 = new Magazine(2, "Tech Monthly", "John Doe");
        LibraryItem item3 = new DVD(3, "Inception", "Christopher Nolan");

        item1.getItemDetails();
        System.out.println("Loan Duration: " + item1.getLoanDuration() + " days\n");

        item2.getItemDetails();
        System.out.println("Loan Duration: " + item2.getLoanDuration() + " days\n");

        item3.getItemDetails();
        System.out.println("Loan Duration: " + item3.getLoanDuration() + " days\n");

        item1.reserveItem("Saksham");
        System.out.println("Available: " + item1.checkAvailability());

        item1.reserveItem("Aman");
    }
}
