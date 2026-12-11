public class LibraryItem {
    private String itemId;
    private String title;
    private int yearPublished;

    public LibraryItem() {
    }

    public LibraryItem {
        this.itemId = itemId;
        this.title = title;
        this.yearPublished = yearPublished;
    }

    public void setitemId(String itemId) {
        this.itemId = itemId;

    public void settitle(String title) {
        this.title = title;
    }

    public void setyearPublished(int yearPublished) {
        this.yearPublished = yearPublished;
}

public String getitemId() {
    return itemId;
}

public String gettitle() {
    return title;
}
public int getyearPublished() {
    return yearPublished;
}

class Book extends LibraryItem {
    private String author;
    private String ISBN;
    private int numberOfCopies;

    public Book(String itemId, String title, int yearPublished, String author, String ISBN, int numberOfCopies) {
        super(itemId, title, yearPublished);
        this.author = author;
        this.ISBN = ISBN;
        this.numberOfCopies = numberOfCopies;

    }

    public void setauthor(String author) {
        this.author = author;
    }   

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public void setnumberOfCopies(int numberOfCopies) {
        this.numberOfCopies = numberOfCopies;

    }

    public String getauthor() {
        return author;
    }

    public String getISBN() {
        return ISBN;
    }


    public int getnumberOfCopies() {
        return numberOfCopies;
    }   

 @Override
    public String toString() {
        return super.toString() + ", Author: " + author + ", ISBN: " + ISBN + ", Copies: " + numberOfCopies;
    }
}


class BorrowableBook extends Book implements Borrowable {
    private String borrowerName;
    private boolean isBorrowed;

    public BorrowableBook() {
        super();
        this.borrowerName = borrowerName;

        this.isBorrowed = isBorrowed;
    }

    public BorrowableBook(String itemId, String title, int yearPublished, String author, String ISBN, int numberOfCopies) {
        super(itemId, title, yearPublished, author, ISBN, numberOfCopies);
        this.borrowerName = borrowerName;
        this.isBorrowed = isBorrowed;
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
    public static void main(String[] args) {
        // Example usage
    }

    public void borrowItem(String borrowerName) {
        if (!isBorrowed) {
            this.borrowerName = borrowerName;
            this.isBorrowed = true;
            System.out.println("Item borrowed by: " + borrowerName);
        } else {
            System.out.println("Item is already borrowed.");
        }
    }
}



