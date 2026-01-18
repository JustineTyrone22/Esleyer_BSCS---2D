import java.util.Scanner;

class Book {
    private String title;
    private String status;

    // Constructor
    public Book(String title) {
        this.title = title;
        this.status = "Available"; // default
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    // Toggle between Available and Borrowed
    public void toggleStatus() {
        if (status.equals("Available")) {
            status = "Borrowed";
        } else {
            status = "Available";
        }
    }

    @Override
    public String toString() {
        return title + " - " + status;
    }
}

public class LibrarySystem {
    private static final int MAX_BOOKS = 5;
    private static Book[] books = new Book[MAX_BOOKS];
    private static int count = 0;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            System.out.print("Choose an option: ");
            
            while (!in.hasNextInt()) { // prevent invalid input crash
                System.out.print("Invalid input. Please enter a number: ");
                in.next();
            }
            choice = in.nextInt();
            in.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addBook(in);
                case 2 -> updateBookStatus(in);
                case 3 -> showBooks();
                case 4 -> generateReport();
                case 5 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice, try again.");
            }

        } while (choice != 5);

        in.close();
    }

    // Menu display
    private static void showMenu() {
        System.out.println("\n===== Library Book Management System =====");
        System.out.println("1. Add Book");
        System.out.println("2. Update Book Status");
        System.out.println("3. Show All Books");
        System.out.println("4. Generate Report");
        System.out.println("5. Exit");
    }

    // Add a new book
    private static void addBook(Scanner in) {
        if (count >= MAX_BOOKS) {
            System.out.println("Library is full. Cannot add more books.");
            return;
        }
        System.out.print("Enter book title: ");
        String title = in.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Title cannot be empty!");
            return;
        }

        books[count++] = new Book(title);
        System.out.println("Book added successfully.");
    }

    // Toggle book status
    private static void updateBookStatus(Scanner in) {
        if (count == 0) {
            System.out.println("No books available to update.");
            return;
        }

        showBooks();
        System.out.print("Enter book number to toggle status: ");
        
        int num = in.nextInt();
        in.nextLine(); // consume newline

        if (num < 1 || num > count) {
            System.out.println("Invalid book number.");
            return;
        }

        books[num - 1].toggleStatus();
        System.out.println("Status updated: " + books[num - 1]);
    }

    // Display all books
    private static void showBooks() {
        if (count == 0) {
            System.out.println("No books in the library.");
            return;
        }
        System.out.println("\n===== Book List =====");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }
    }

    // Generate report of available/borrowed books
    private static void generateReport() {
        if (count == 0) {
            System.out.println("No books in the library.");
            return;
        }

        int available = 0, borrowed = 0;
        for (int i = 0; i < count; i++) {
            if (books[i].getStatus().equals("Available")) {
                available++;
            } else {
                borrowed++;
            }
        }

        System.out.println("\n===== Library Report =====");
        System.out.println("Total books: " + count);
        System.out.println("Available: " + available);
        System.out.println("Borrowed: " + borrowed);
    }
}
