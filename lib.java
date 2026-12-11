// ==========================================
// 1. Interface: Borrowable
// ==========================================
interface Borrowable {
    void borrowItem(String borrowerName);
    void returnItem();
}

// ==========================================
// 2. Base Class: LibraryItem
// ==========================================
class LibraryItem {
    private String itemId;
    private String title;
    private int yearPublished;

    // Constructors
    public LibraryItem() {
        this.itemId = "Unknown";
        this.title = "Untitled";
        this.yearPublished = 0;
    }

    public LibraryItem(String itemId, String title, int yearPublished) {
        this.itemId = itemId;
        this.title = title;
        this.yearPublished = yearPublished;
    }

    // Getters and Setters
    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYearPublished() {
        return yearPublished;
    }

    public void setYearPublished(int yearPublished) {
        this.yearPublished = yearPublished;
    }

    // toString Method
    @Override
    public String toString() {
        return "Item ID: " + itemId + ", Title: " + title + ", Year Published: " + yearPublished;
    }
}

// ==========================================
// 3. Subclass: Book (Extends LibraryItem)
// ==========================================
class Book extends LibraryItem {
    private String author;
    private String ISBN;
    private int numberOfCopies;

    // Constructors
    public Book() {
        super();
        this.author = "Unknown";
        this.ISBN = "000-0000000000";
        this.numberOfCopies = 0;
    }

    public Book(String itemId, String title, int yearPublished, String author, String ISBN, int numberOfCopies) {
        super(itemId, title, yearPublished);
        this.author = author;
        this.ISBN = ISBN;
        this.numberOfCopies = numberOfCopies;
    }

    // Getters and Setters
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int getNumberOfCopies() {
        return numberOfCopies;
    }

    public void setNumberOfCopies(int numberOfCopies) {
        this.numberOfCopies = numberOfCopies;
    }

    // toString Method
    @Override
    public String toString() {
        return super.toString() + ", Author: " + author + ", ISBN: " + ISBN + ", Copies: " + numberOfCopies;
    }
}

// ==========================================
// 4. Concrete Subclass: BorrowableBook
// ==========================================
class BorrowableBook extends Book implements Borrowable {
    private String borrowerName;
    private boolean isBorrowed;

    // Constructors
    public BorrowableBook() {
        super();
        this.borrowerName = "None";
        this.isBorrowed = false;
    }

    public BorrowableBook(String itemId, String title, int yearPublished, String author, String ISBN, int numberOfCopies) {
        super(itemId, title, yearPublished, author, ISBN, numberOfCopies);
        this.borrowerName = "None";
        this.isBorrowed = false;
    }

    // Getters and Setters
    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean isBorrowed) {
        this.isBorrowed = isBorrowed;
    }

    // Interface Method Implementation
    @Override
    public void borrowItem(String borrowerName) {
        if (!isBorrowed && getNumberOfCopies() > 0) {
            this.isBorrowed = true;
            this.borrowerName = borrowerName;
            setNumberOfCopies(getNumberOfCopies() - 1);
            System.out.println("Book '" + getTitle() + "' successfully borrowed by " + borrowerName + ".");
        } else if (isBorrowed) {
            System.out.println("Sorry, '" + getTitle() + "' is currently borrowed by " + this.borrowerName + ".");
        } else {
            System.out.println("Sorry, no copies of '" + getTitle() + "' are available.");
        }
    }

    @Override
    public void returnItem() {
        if (isBorrowed) {
            System.out.println("Book '" + getTitle() + "' returned by " + borrowerName + ".");
            this.isBorrowed = false;
            this.borrowerName = "None";
            setNumberOfCopies(getNumberOfCopies() + 1);
        } else {
            System.out.println("This book is not currently marked as borrowed.");
        }
    }

    // ==========================================
    // Method Overloading: calculateFine()
    // ==========================================
    
    // Version 1: Calculates standard fine based on overdue days ($0.50/day)
    public double calculateFine(int daysOverdue) {
        double ratePerDay = 0.50;
        return daysOverdue * ratePerDay;
    }

    // Version 2: Calculates fine with a custom daily rate
    public double calculateFine(int daysOverdue, double dailyRate) {
        return daysOverdue * dailyRate;
    }

    // Version 3: Calculates fine with a fixed processing fee added
    public double calculateFine(int daysOverdue, double dailyRate, double processingFee) {
        return (daysOverdue * dailyRate) + processingFee;
    }

    // toString Method
    @Override
    public String toString() {
        return super.toString() + ", Is Borrowed: " + isBorrowed + ", Borrower: " + borrowerName;
    }
}

// ==========================================
// 5. Main Class to Test Functionality
// ==========================================
public class Main {
    public static void main(String[] args) {
        // Create a BorrowableBook object
        BorrowableBook book1 = new BorrowableBook(
            "LIB-101", 
            "Java Programming Principles", 
            2022, 
            "Dr. John Smith", 
            "978-3-16-148410-0", 
            3
        );

        System.out.println("=== Initial Book Details ===");
        System.out.println(book1);
        System.out.println();

        // Test borrowing
        System.out.println("=== Testing Borrow Method ===");
        book1.borrowItem("Alice Johnson");
        System.out.println("Updated Details: " + book1);
        System.out.println();

        // Attempt borrowing again while already borrowed
        System.out.println("=== Testing Duplicate Borrow Attempt ===");
        book1.borrowItem("Bob Williams");
        System.out.println();

        // Demonstrate Method Overloading for calculateFine()
        System.out.println("=== Testing Overloaded calculateFine() Methods ===");
        int daysOverdue = 5;
        
        // Version 1 (default rate)
        double fine1 = book1.calculateFine(daysOverdue);
        System.out.printf("Fine for %d days overdue (Standard Rate): $%.2f%n", daysOverdue, fine1);

        // Version 2 (custom rate)
        double customRate = 1.25;
        double fine2 = book1.calculateFine(daysOverdue, customRate);
        System.out.printf("Fine for %d days overdue at $%.2f/day: $%.2f%n", daysOverdue, customRate, fine2);

        // Version 3 (custom rate + fixed fee)
        double processFee = 5.00;
        double fine3 = book1.calculateFine(daysOverdue, customRate, processFee);
        System.out.printf("Fine for %d days overdue at $%.2f/day + $%.2f fee: $%.2f%n", daysOverdue, customRate, processFee, fine3);
        System.out.println();

        // Test returning the book
        System.out.println("=== Testing Return Method ===");
        book1.returnItem();
        System.out.println("Final Details: " + book1);
    }
}
    

