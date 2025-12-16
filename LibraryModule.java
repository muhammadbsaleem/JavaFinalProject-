import java.util.Scanner;

/**
 * LibraryModule
 * -------------
 * Module 4: Library operations.
 */
public class LibraryModule {

    private final LibraryDatabaseManager libraryDb;
    private final Scanner scanner;

    public LibraryModule(LibraryDatabaseManager libraryDb, Scanner scanner) {
        this.libraryDb = libraryDb;
        this.scanner = scanner;
    }

    public void showMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Library Module ---");
            System.out.println("1. Add Book");
            System.out.println("2. List All Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addBook();
                case "2" -> libraryDb.listAllBooks();
                case "3" -> borrowBook();
                case "4" -> returnBook();
                case "5" -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void addBook() {
        System.out.println("\n[Add New Book]");
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Author: ");
        String author = scanner.nextLine();

        libraryDb.addBook(isbn, title, author);
    }

    private void borrowBook() {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Borrower ID (student/faculty/staff): ");
        String borrowerId = scanner.nextLine();

        libraryDb.borrowBook(isbn, borrowerId);
    }

    private void returnBook() {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Borrower ID: ");
        String borrowerId = scanner.nextLine();

        libraryDb.returnBook(isbn, borrowerId);
    }
}
