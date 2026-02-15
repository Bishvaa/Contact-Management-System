import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ContactManager manager = new ContactManager();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Contact System ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = -1;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {
                case 1:
                    add();
                    break;
                case 2:
                    manager.viewContacts();
                    break;
                case 3:
                    update();
                    break;
                case 4:
                    delete();
                    break;
                case 5:
                    System.out.println("Bye!");
                    running = false;
                    break;
                default:
                    System.out.println("Try again.");
            }
        }
        scanner.close();
    }

    private static void add() {
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        Contact c = new Contact(name, phone, email);
        manager.addContact(c);
    }

    private static void update() {
        System.out.print("Phone to update: ");
        String phone = scanner.nextLine();

        System.out.print("New Name (enter to skip): ");
        String name = scanner.nextLine();
        System.out.print("New Email (enter to skip): ");
        String email = scanner.nextLine();

        manager.updateContact(phone, name, email);
    }

    private static void delete() {
        System.out.print("Phone to delete: ");
        String phone = scanner.nextLine();
        manager.deleteContact(phone);
    }
}
