public class MyBookList {
    public static void main(String[] args) {

        // Creating 5 Book objects
        Book book1 = new Book("Rich Dad Poor Dad", "Robert Kiyosaki", 1997, 0);
        Book book2 = new Book("The Power of Habit", "Charles Duhigg", 2012, 0);
        Book book3 = new Book("Atomic Habits", "James Clear", 2018, 0);
        Book book4 = new Book("Java Programming", "John Doe", 2020, 0);
        Book book5 = new Book("Clean Code", "Robert Martin", 2008, 0); // this one’s your favorite

        // Display all books
        System.out.println("=== Book List ===");
        book1.displayDetails();
        System.out.println();
        book2.displayDetails();
        System.out.println();
        book3.displayDetails();
        System.out.println();
        book4.displayDetails();
        System.out.println();
        book5.displayDetails();
        System.out.println();

        // Update page numbers for some books
        System.out.println("=== Updating Pages ===");
        book1.changePage(50);
        book3.changePage(100);
        System.out.println();

        // Display updated books
        book1.displayDetails();
        System.out.println();
        book3.displayDetails();
        System.out.println();

        // Update your favorite book's page
        System.out.println("=== Favorite Book Page Update ===");
        book5.changePage(45);
        System.out.println();

        // Display favorite book details again
        book5.displayDetails();
        System.out.println();

        // Update author of "Java Programming"
        System.out.println("=== Updating Author ===");
        book4.changeAuthor("Jane Smith");
        System.out.println();

        // Display the updated book
        book4.displayDetails();
        System.out.println();

        // Create an array of all books
        Book[] books = { book1, book2, book3, book4, book5 };

        // Display only books published after 2010
        System.out.println("=== Books Published After 2010 ===");
        for (Book b : books) {
            if (b.getYearPublished() > 2010) {
                System.out.println(b.getTitle());
            }
        }
        System.out.println();

        // End of program message
        System.out.println("=== End of Program ===");
    }
}
