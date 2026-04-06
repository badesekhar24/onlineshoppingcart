package onlineshopping;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Product> products = new ArrayList<>();
    private static List<User> users = new ArrayList<>();
    private static User currentUser = null;
    private static ShoppingCart cart = new ShoppingCart();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeProducts();
        initializeUsers();
        displayWelcomeScreen();

        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                showMainMenu();
            }
        }
    }

    private static void displayWelcomeScreen() {
        System.out.println("===============================================");
        System.out.println("        WELCOME TO SHOPPING CART SYSTEM        ");
        System.out.println("===============================================");
    }

    private static void initializeProducts() {
        products.add(new Product("P001", "Laptop", "Electronics", 999.99, 10, "High-performance laptop", "Dell"));
        products.add(new Product("P002", "Smartphone", "Electronics", 699.99, 15, "Latest model smartphone", "Samsung"));
        products.add(new Product("P003", "Headphones", "Audio", 199.99, 30, "Wireless headphones", "Sony"));
    }

    private static void initializeUsers() {
        users.add(new User("U001", "John Doe", "john@email.com", "pass123", "123 Main St", "555-0101"));
    }

    private static void showLoginMenu() {
        System.out.println("\n1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Choose option: ");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                register();
                break;
            case 3:
                System.out.println("Goodbye!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option!");
        }
    }

    private static void login() {
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        for (User user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                currentUser = user;
                cart = new ShoppingCart();
                System.out.println("Login successful! Welcome " + user.getName());
                return;
            }
        }
        System.out.println("Invalid credentials!");
    }

    private static void register() {
        String userId = "U" + String.format("%03d", users.size() + 1);

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        for (User user : users) {
            if (user.getEmail().equals(email)) {
                System.out.println("Email already registered!");
                return;
            }
        }

        System.out.print("Password: ");
        String password = scanner.nextLine();

        System.out.print("Address: ");
        String address = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        User newUser = new User(userId, name, email, password, address, phone);
        users.add(newUser);
        currentUser = newUser;
        cart = new ShoppingCart();

        System.out.println("Registration successful! Welcome " + name);
    }

    private static void showMainMenu() {
        System.out.println("\n1. Browse Products");
        System.out.println("2. View Cart");
        System.out.println("3. Logout");
        System.out.print("Choose option: ");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                browseProducts();
                break;
            case 2:
                viewCart();
                break;
            case 3:
                logout();
                break;
            default:
                System.out.println("Invalid option!");
        }
    }

    private static void browseProducts() {
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i).getName() +
                    " - $" + products.get(i).getPrice());
        }

        System.out.print("Select product number to add to cart (0 to return): ");
        int choice = getIntInput();

        if (choice > 0 && choice <= products.size()) {
            addToCart(products.get(choice - 1));
        }
    }

    private static void addToCart(Product product) {
        System.out.print("Enter quantity: ");
        int quantity = getIntInput();
        cart.addItem(product, quantity);
        System.out.println("Added to cart.");
    }

    private static void viewCart() {
        cart.displayCart();
    }

    private static void logout() {
        currentUser = null;
        cart.clearCart();
        System.out.println("Logged out successfully.");
    }

    // ✅ FIXED SAFE INPUT METHOD
    private static int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Enter valid number: ");
            }
        }
    }
}