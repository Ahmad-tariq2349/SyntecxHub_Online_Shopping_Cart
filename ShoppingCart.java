import java.util.*;

public class ShoppingCart {

    // Store available products and prices
    static HashMap<String, Double> productPrices = new HashMap<>();

    // Store cart items and quantities
    static HashMap<String, Integer> cart = new HashMap<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Available products
        productPrices.put("Laptop", 80000.0);
        productPrices.put("Mouse", 1500.0);
        productPrices.put("Keyboard", 3000.0);
        productPrices.put("Headphones", 5000.0);
        productPrices.put("Monitor", 25000.0);

        int choice;

        do {
            System.out.println("\n===== ONLINE SHOPPING CART =====");
            System.out.println("1. View Products");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Calculate Total Price");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    viewProducts();
                    break;

                case 2:
                    addToCart(sc);
                    break;

                case 3:
                    viewCart();
                    break;

                case 4:
                    calculateTotal();
                    break;

                case 5:
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        sc.close();
    }

    // Display available products
    public static void viewProducts() {
        System.out.println("\nAvailable Products:");

        for (String item : productPrices.keySet()) {
            System.out.println(item + " - Rs." + productPrices.get(item));
        }
    }

    // Add item to cart
    public static void addToCart(Scanner sc) {

        System.out.print("Enter product name: ");
        String item = sc.nextLine();

        if (productPrices.containsKey(item)) {

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            cart.put(item, cart.getOrDefault(item, 0) + quantity);

            System.out.println(quantity + " " + item + "(s) added to cart.");

        } else {
            System.out.println("Product not found!");
        }
    }

    // View cart items
    public static void viewCart() {

        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("\nItems in Cart:");

        for (String item : cart.keySet()) {
            System.out.println(item + " | Quantity: " + cart.get(item)
                    + " | Price: Rs." + productPrices.get(item));
        }
    }

    // Calculate total bill
    public static void calculateTotal() {

        double total = 0;

        for (String item : cart.keySet()) {
            total += productPrices.get(item) * cart.get(item);
        }

        System.out.println("\nTotal Price = Rs." + total);
    }
}