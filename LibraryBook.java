public class LibraryBook extends BookItem {

    private boolean isAvailable;
    private String issuedTo;

    // Constructor 1 (Mandatory fields)
    public LibraryBook(String title, int bookId, String author) {
        super(title, bookId, author);
        this.isAvailable = true;
        this.issuedTo = "None";
    }

    // Constructor 2 (All fields)
    public LibraryBook(String title, int bookId, String author, boolean isAvailable, String issuedTo) {
        super(title, bookId, author);
        this.isAvailable = isAvailable;
        this.issuedTo = issuedTo;
    }

    // Getters & Setters (Encapsulation)
    public boolean isAvailable() {
        return isAvailable;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setIssuedTo(String issuedTo) {
        this.issuedTo = issuedTo;
    }

    // Abstract method implementation
    @Override
    public void displayBookDetails() {
        System.out.println("Title: " + title);
        System.out.println("Book ID: " + bookId);
        System.out.println("Author: " + author);
        System.out.println("Available: " + isAvailable);
        System.out.println("Issued To: " + issuedTo);
    }

    // issueBook() – version 1
    public void issueBook(String studentName) {
        if (isAvailable) {
            isAvailable = false;
            issuedTo = studentName;
            System.out.println("Book issued to " + studentName);
        } else {
            System.out.println("Book already issued!");
        }
    }

    // issueBook() – version 2 (Method Overloading)
    public void issueBook(String studentName, int issueDurationDays) {
        if (issueDurationDays > MAX_ISSUE_DAYS) {
            System.out.println("Issue duration exceeds MAX_ISSUE_DAYS");
            return;
        }
        issueBook(studentName);
        System.out.println("Issued for " + issueDurationDays + " days");
    }

    public void returnBook() {
        isAvailable = true;
        issuedTo = "None";
        System.out.println("Book returned successfully");
    }
}
