
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {
            System.out.println("\n===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");

            choice = readInt(input, "Enter choice: ");

            switch (choice) {

                case 1:
                    addItem(input, library);
                    break;

                case 2:
                    addMember(input, library);
                    break;

                case 3:
                    borrowItem(input, library);
                    break;

                case 4:
                    returnItem(input, library);
                    break;

                case 5:
                    library.listCatalog();
                    break;

                case 6:
                    library.printReport();
                    break;

                case 7:
                    System.out.println("Thank you for using the Library System!");
                    break;

                default:
                    System.out.println("Invalid choice. Please choose from 1 to 7.");
            }

        } while (choice != 7);

        input.close();
    }

    // Read integer safely
    private static int readInt(Scanner input, String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(input.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    // Add Item
    private static void addItem(Scanner input, Library library) {

        System.out.println("\nChoose Item Type:");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        int type = readInt(input, "Enter type: ");

        try {
            System.out.print("Enter title: ");
            String title = input.nextLine();

            LibraryItem item;

            switch (type) {

                case 1:
                    System.out.print("Enter author: ");
                    String author = input.nextLine();

                    int pages = readInt(input, "Enter pages: ");

                    item = new Book(title, author, pages);
                    break;

                case 2:
                    int issueNumber = readInt(input, "Enter issue number: ");

                    item = new Magazine(title, issueNumber);
                    break;

                case 3:
                    int runtime = readInt(input, "Enter runtime in minutes: ");

                    item = new DVD(title, runtime);
                    break;

                default:
                    System.out.println("Invalid item type.");
                    return;
            }

            library.addItem(item);

            System.out.println("Item added successfully!");
            System.out.println("Item ID: " + item.getId());

        } catch (IllegalArgumentException e) {
            System.out.println("Could not add item: " + e.getMessage());
        }
    }

    // Add Member
    private static void addMember(Scanner input, Library library) {

        try {
            System.out.print("Enter member ID: ");
            String memberId = input.nextLine();

            System.out.print("Enter member name: ");
            String name = input.nextLine();

            int maxAllowed = readInt(input, "Enter maximum allowed items: ");

            Member member = new Member(memberId, name, maxAllowed);

            library.addMember(member);

            System.out.println("Member added successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Could not add member: " + e.getMessage());
        }
    }

    // Borrow Item
    private static void borrowItem(Scanner input, Library library) {

        System.out.print("Enter member ID: ");
        String memberId = input.nextLine();

        System.out.print("Enter item ID: ");
        String itemId = input.nextLine();

        try {
            library.borrowItem(memberId, itemId);

        } catch (LibraryException e) {
            System.out.println("Could not borrow: " + e.getMessage());
        }
    }

    // Return Item
    private static void returnItem(Scanner input, Library library) {

        System.out.print("Enter member ID: ");
        String memberId = input.nextLine();

        System.out.print("Enter item ID: ");
        String itemId = input.nextLine();

        try {
            library.returnItem(memberId, itemId);

        } catch (LibraryException e) {
            System.out.println("Could not return: " + e.getMessage());
        }
    }
}
