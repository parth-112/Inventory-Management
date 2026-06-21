import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DatabaseHelper.createTables();
        InventoryManager manager = new InventoryManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== JAVA INVENTORY CLI ===");
            System.out.println("1. View Inventory");
            System.out.println("2. Add New Product");
            System.out.println("3. Update Stock Quantity");
            System.out.println("4. Exit");
            System.out.print("Select option: ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        manager.displayProducts();
                        break;
                    case "2":
                        System.out.print("Enter product name: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Enter unit price (e.g. 19.99): ");
                        double price = Double.parseDouble(scanner.nextLine().trim());
                        System.out.print("Enter starting quantity: ");
                        int qty = Integer.parseInt(scanner.nextLine().trim());

                        manager.addProduct(name, price, qty);
                        break;
                    case "3":
                        System.out.print("Enter Product ID to update: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Enter the NEW total stock: ");
                        int newQty = Integer.parseInt(scanner.nextLine().trim());

                        manager.updateStock(id, newQty);
                        break;
                    case "4":
                        System.out.println("Shutting down. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("[-] Invalid input. Choose 1 - 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\n[-] Input error: Please enter valid numbers.");
            }
        }
        scanner.close();
    }
}