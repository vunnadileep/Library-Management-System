import java.util.ArrayList;

public class LibraryUtility {

    // Static utility method
    public static int countTotalBooks(ArrayList<LibraryBook> books) {
        return books.size();
    }

    // Static utility method
    public static void displaySystemMessage() {
        System.out.println("Welcome to Library Management System");
    }

    public static void main(String[] args) {

        displaySystemMessage();

        LibraryBook book1 = new LibraryBook("Java Basics", 101, "James Gosling");
        LibraryBook book2 = new LibraryBook("OOP Concepts", 102, "Herbert Schildt");

        ReferenceBook refBook = new ReferenceBook("Encyclopedia", 201, "Oxford");

        // Overloaded method
        book1.issueBook("Dileep");
        book2.issueBook("Sagar", 5);

        // Overridden method
        refBook.issueBook("Student");

        book1.returnBook();

        // Polymorphism
        LibraryBook polyBook = new ReferenceBook("Dictionary", 301, "Webster");
        polyBook.issueBook("User");

        ArrayList<LibraryBook> list = new ArrayList<>();
        list.add(book1);
        list.add(book2);

        System.out.println("Total Books: " + countTotalBooks(list));
    }
}

