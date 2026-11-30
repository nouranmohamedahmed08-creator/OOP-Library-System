package librarysystem;

import java.util.Scanner;

/** Runs the menu-driven Library Lending System. */
public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final Library LIBRARY = new Library();

    public static void main(String[] args) {
        int choice;

        do {
            printMenu();
            choice = readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1:
                        addItem();
                        break;
                    case 2:
                        addMember();
                        break;
                    case 3:
                        borrowItem();
                        break;
                    case 4:
                        returnItem();
                        break;
                    case 5:
                        LIBRARY.listCatalog();
                        break;
                    case 6:
                        LIBRARY.printReport();
                        break;
                    case 7:
                        LIBRARY.searchByTitle(readText("Enter title to search: "));
                        break;
                    case 8:
                        LIBRARY.listAvailableItems();
                        break;
                    case 9:
                        System.out.println("Thank you for using Library Lending System.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please select a menu option.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid data: " + ex.getMessage());
            }

            System.out.println();
        } while (choice != 9);

        INPUT.close();
    }

    private static void printMenu() {
        System.out.println("===== Library Lending System =====");
        System.out.println("1. Add Item");
        System.out.println("2. Add Member");
        System.out.println("3. Borrow Item");
        System.out.println("4. Return Item");
        System.out.println("5. List Catalog");
        System.out.println("6. Report");
        System.out.println("7. Search Item by Title (Bonus)");
        System.out.println("8. Show Available Items Only (Bonus)");
        System.out.println("9. Exit");
    }

    private static void addItem() {
        System.out.println("Choose item type: 1. Book  2. Magazine  3. DVD");
        int type = readInt("Type: ");
        String title = readText("Title: ");

        LibraryItem item;
        switch (type) {
            case 1:
                String author = readText("Author: ");
                int pages = readInt("Pages: ");
                item = new Book(title, author, pages);
                break;
            case 2:
                int issueNumber = readInt("Issue number: ");
                item = new Magazine(title, issueNumber);
                break;
            case 3:
                int runtime = readInt("Runtime in minutes: ");
                item = new DVD(title, runtime);
                break;
            default:
                System.out.println("Invalid item type.");
                return;
        }

        LIBRARY.addItem(item);
        System.out.println("Item added successfully. ID: " + item.getId());
    }

    private static void addMember() {
        String id = readText("Member ID: ");
        String name = readText("Member name: ");
        int maxAllowed = readInt("Maximum items allowed: ");
        LIBRARY.addMember(new Member(id, name, maxAllowed));
        System.out.println("Member added successfully.");
    }

    private static void borrowItem() {
        String memberId = readText("Member ID: ");
        String itemId = readText("Item ID: ");
        try {
            LIBRARY.borrowItem(memberId, itemId);
            System.out.println("Borrowed " + itemId + " to " + memberId + ".");
        } catch (LibraryException ex) {
            System.out.println("Could not borrow: " + ex.getMessage());
        }
    }

    private static void returnItem() {
        String memberId = readText("Member ID: ");
        String itemId = readText("Item ID: ");
        try {
            LIBRARY.returnItem(memberId, itemId);
            System.out.println("Returned " + itemId + " from " + memberId + ".");
        } catch (LibraryException ex) {
            System.out.println("Could not return: " + ex.getMessage());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return INPUT.nextLine().trim();
    }
}
