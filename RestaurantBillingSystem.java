import java.util.Scanner;

/**
 * Restaurant Billing System - console application using core Java only.
 * Run: javac *.java   then   java RestaurantBillingSystem
 */
public class RestaurantBillingSystem {
    private final Scanner scanner = new Scanner(System.in);
    private final Menu menu = new Menu();
    private Order order = new Order();

    public static void main(String[] args) {
        new RestaurantBillingSystem().run();
    }

    private void run() {
        System.out.println("*****************************************");
        System.out.println("     WELCOME TO TASTY BITES RESTAURANT");
        System.out.println("*****************************************");

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = readLine("Enter your choice: ");
            if (choice == null) {            // input ended (e.g. Ctrl+D)
                break;
            }
            switch (choice.trim()) {
                case "1":
                    menu.display();
                    break;
                case "2":
                    addItem();
                    break;
                case "3":
                    removeItem();
                    break;
                case "4":
                    order.display();
                    break;
                case "5":
                    generateBill();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 0 to 5.");
            }
        }
        System.out.println("\nThank you for using the Restaurant Billing System. Goodbye!");
    }

    private void printMainMenu() {
        System.out.println();
        System.out.println("------------- MAIN MENU -------------");
        System.out.println("1. Display Menu");
        System.out.println("2. Add Item to Order");
        System.out.println("3. Remove Item from Order");
        System.out.println("4. View Current Order");
        System.out.println("5. Generate Bill");
        System.out.println("0. Exit");
        System.out.println("-------------------------------------");
    }

    private void addItem() {
        try {
            int id = readInt("Enter item number: ");
            MenuItem item = menu.getItem(id);           // may throw InvalidItemException
            int qty = readQuantity("Enter quantity: ");  // may throw InvalidQuantityException
            order.addItem(item, qty);
            System.out.println("Added: " + qty + " x " + item.getName());
        } catch (InvalidItemException | InvalidQuantityException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void removeItem() {
        if (order.isEmpty()) {
            System.out.println("Your order is empty. Nothing to remove.");
            return;
        }
        order.display();
        try {
            int id = readInt("Enter item number to remove: ");
            int qty = readQuantity("Enter quantity to remove: ");
            order.removeItem(id, qty);
            System.out.println("Order updated.");
        } catch (InvalidItemException | InvalidQuantityException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void generateBill() {
        if (order.isEmpty()) {
            System.out.println("Your order is empty. Please add items first.");
            return;
        }
        order.display();
        String confirm = readLine("Confirm order and print bill? (y/n): ");
        if (confirm != null && confirm.trim().equalsIgnoreCase("y")) {
            new Bill(order).print();
            order = new Order();                         // start a fresh order for the next customer
            System.out.println("\nReady for the next customer.");
        } else {
            System.out.println("Bill cancelled. You can keep editing your order.");
        }
    }

    // ---------- input helpers ----------

    private String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine();
    }

    /** Reads an item number; a non-numeric entry is reported as an invalid item. */
    private int readInt(String prompt) throws InvalidItemException {
        String text = readLine(prompt);
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new InvalidItemException("Item number must be a whole number.");
        }
    }

    /** Reads a quantity; a non-numeric entry is reported as an invalid quantity. */
    private int readQuantity(String prompt) throws InvalidQuantityException {
        String text = readLine(prompt);
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new InvalidQuantityException("Quantity must be a whole number.");
        }
    }
}
