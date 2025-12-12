import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Store store = new Store();
        Scanner scanner = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== STORE MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Sell Product");
            System.out.println("4. Restock Product");
            System.out.println("5. Search Product");
            System.out.println("6. Low Stock Alert");
            System.out.println("7. Inventory Value");
            System.out.println("8. Sales Report");
            System.out.println("9. Best Selling Product");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Code: ");
                    int code = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Price: ");
                    double price = scanner.nextDouble();
                    System.out.print("Stock: ");
                    int stock = scanner.nextInt();

                    Product p = new Product(code, name, price, stock);
                    boolean added = store.addProduct(p);

                    if (added) System.out.println("Product added!");
                    else System.out.println("Duplicate code!");
                }

                case 2 -> store.displayProducts();

                case 3 -> {
                    System.out.print("Enter code: ");
                    int code = scanner.nextInt();
                    Product p = store.findByCode(code);

                    if (p == null) System.out.println("Not found!");
                    else {
                        System.out.print("Quantity: ");
                        int qty = scanner.nextInt();
                        boolean ok = p.sell(qty);

                        if (ok) System.out.println("Sold!");
                        else System.out.println("Not enough stock!");
                    }
                }

                case 4 -> {
                    System.out.print("Enter code: ");
                    int code = scanner.nextInt();
                    Product p = store.findByCode(code);

                    if (p == null) System.out.println("Not found!");
                    else {
                        System.out.print("Restock quantity: ");
                        int qty = scanner.nextInt();
                        p.restock(qty);
                        System.out.println("Restocked!");
                    }
                }

                case 5 -> {
                    System.out.print("Enter code: ");
                    int code = scanner.nextInt();
                    Product p = store.findByCode(code);

                    if (p == null) System.out.println("Not found!");
                    else System.out.println(p);
                }

                case 6 -> store.showLowStock();

                case 7 -> System.out.println("Total Inventory Value: $" + store.inventoryValue());

                case 8 -> store.salesReport();

                case 9 -> {
                    Product best = store.bestSelling();
                    if (best == null) System.out.println("No products.");
                    else System.out.println("Best Selling: " + best);
                }

                case 0 -> System.out.println("Exiting...");

                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }
}
