public class Book {
    // Private attributes
    private String title;
    private String author;
    private int yearPublished;
    private int currentPage;

    // Constructor
    public Book(String title, String author, int yearPublished, int currentPage) {
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
        this.currentPage = currentPage;
    }

    // Method to display the book details
    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year Published: " + yearPublished);
        System.out.println("Current Page: " + currentPage);
    }

    // Method to change the current page
    public void changePage(int newPage) {
        if (newPage < 0) {
            System.out.println("Invalid page number!");
        } else {
            currentPage = newPage;
            System.out.println("You are now on page " + currentPage);
        }
    }

    // Method to change the author
    public void changeAuthor(String newAuthor) {
        author = newAuthor;
        System.out.println("Author has been updated to: " + author);
    }

    // Getters for title and yearPublished
    public String getTitle() {
        return title;
    }

    public int getYearPublished() {
        return yearPublished;
    }
}
