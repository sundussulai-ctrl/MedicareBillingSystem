package utility;

import java.util.ArrayList;
import java.util.Scanner;

public class UtilityMenu {

    public static void main(String[] args) {

        ArrayList<String> services = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Utility Menu ---");
            System.out.println("1. Add Service");
            System.out.println("2. Display Services");
            System.out.println("3. Remove Service");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter service name: ");
                    String service = scanner.nextLine();
                    services.add(service);
                    System.out.println("Service added successfully.");
                    break;

                case 2:
                    System.out.println("\nAvailable Services:");
                    if (services.isEmpty()) {
                        System.out.println("No services available.");
                    } else {
                        for (String s : services) {
                            System.out.println("- " + s);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter service name to remove: ");
                    String removeService = scanner.nextLine();
                    if (services.remove(removeService)) {
                        System.out.println("Service removed successfully.");
                    } else {
                        System.out.println("Service not found.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting Utility Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);

        scanner.close();
    }
}
