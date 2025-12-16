import java.util.Scanner;

/**
 * FinanceModule
 * -------------
 * Module 5: Payments.
 */
public class FinanceModule {

    private final PaymentDatabaseManager paymentDb;
    private final Scanner scanner;

    public FinanceModule(PaymentDatabaseManager paymentDb, Scanner scanner) {
        this.paymentDb = paymentDb;
        this.scanner = scanner;
    }

    public void showMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Finance Module ---");
            System.out.println("1. Add Payment");
            System.out.println("2. View Payments for Person");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addPayment();
                case "2" -> listPayments();
                case "3" -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void addPayment() {
        System.out.println("\n[Add Payment]");
        System.out.print("Person ID: ");
        String personId = scanner.nextLine();

        System.out.print("Role (STUDENT / FACULTY / STAFF): ");
        String role = scanner.nextLine();

        System.out.print("Amount: ");
        double amount = Double.parseDouble(scanner.nextLine());

        System.out.print("Description (e.g. Tuition Fall 2025): ");
        String description = scanner.nextLine();

        paymentDb.addPayment(personId, role, amount, description);
    }

    private void listPayments() {
        System.out.print("Person ID: ");
        String personId = scanner.nextLine();
        paymentDb.listPaymentsForPerson(personId);
    }
}
