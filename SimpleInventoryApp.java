import java.util.HashMap;
import java.util.Scanner;

public class SimpleInventoryApp {
    private static HashMap<String, Integer> inventory = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Inventory Management ---");
            System.out.println("1. Add Item");
            System.out.println("2. List Items");
            System.out.println("3. Update Item");
            System.out.println("4. Delete Item");
            System.out.println("5. Exit");
            int choice = getIntInput("Choose an option (1-5): ");

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    listItems();
                    break;
                case 3:
                    updateItem();
                    break;
                case 4:
                    deleteItem();
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please select a number between 1 and 5.");
            }
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, please enter a valid number.");
            }
        }
    }

    private static void addItem() {
        System.out.print("Enter item name: ");
        String name = scanner.nextLine().trim();
        int qty = getIntInput("Enter quantity to add: ");

        inventory.put(name, inventory.getOrDefault(name, 0) + qty);
        System.out.println("Item '" + name + "' added/updated with quantity " + inventory.get(name) + ".");
    }

    private static void listItems() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        System.out.println("Current Inventory:");
        inventory.forEach((name, qty) -> System.out.println(" - " + name + ": " + qty));
    }

    private static void updateItem() {
        System.out.print("Enter item name to update: ");
        String name = scanner.nextLine().trim();
        if (!inventory.containsKey(name)) {
            System.out.println("Item '" + name + "' not found in inventory.");
            return;
        }
        int qty = getIntInput("Enter new quantity for '" + name + "': ");
        inventory.put(name, qty);
        System.out.println("Item '" + name + "' updated to quantity " + qty + ".");
    }

    private static void deleteItem() {
        System.out.print("Enter item name to delete: ");
        String name = scanner.nextLine().trim();
        if (inventory.remove(name) != null) {
            System.out.println("Item '" + name + "' deleted from inventory.");
        } else {
            System.out.println("Item '" + name + "' not found in inventory.");
        }
    }
}
