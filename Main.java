import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static String[] foods = {
        "Cheese Pizza",
        "Veg Burger",
        "Chicken Biryani",
        "Italian Pasta",
        "Sandwich",
        "French Fries"
    };

    static int[] prices = {
        199, 129, 249, 179, 99, 89
    };

    static int[] quantity = new int[6];

    static void showMenu() {

        System.out.println("\n========== DASHDROP ==========");
        System.out.println("       FOOD ORDERING SYSTEM");
        System.out.println("==============================");

        for (int i = 0; i < foods.length; i++) {
            System.out.println(
                (i + 1) + ". " + foods[i] +
                " - Rs." + prices[i]
            );
        }

        System.out.println("7. View Cart");
        System.out.println("8. Remove Item");
        System.out.println("9. Checkout");
        System.out.println("0. Exit");

        System.out.println("==============================");
    }

    static void addFood() {

        System.out.print("Enter food number (1-6): ");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= 6) {

            System.out.print("Enter quantity: ");
            int q = sc.nextInt();

            if (q > 0) {
                quantity[choice - 1] += q;

                System.out.println(
                    foods[choice - 1] +
                    " added to cart successfully!"
                );
            } else {
                System.out.println("Invalid quantity!");
            }

        } else {
            System.out.println("Invalid food number!");
        }
    }

    static int calculateTotal() {

        int total = 0;

        for (int i = 0; i < 6; i++) {
            total += prices[i] * quantity[i];
        }

        return total;
    }

    static void viewCart() {

        System.out.println("\n========== YOUR CART ==========");

        boolean empty = true;

        for (int i = 0; i < 6; i++) {

            if (quantity[i] > 0) {

                empty = false;

                System.out.println(
                    foods[i] + " x " + quantity[i] +
                    " = Rs." +
                    (prices[i] * quantity[i])
                );
            }
        }

        if (empty) {
            System.out.println("Your cart is empty!");
        }

        System.out.println("-------------------------------");
        System.out.println("Total Amount: Rs." + calculateTotal());
        System.out.println("==============================");
    }

    static void removeItem() {

        System.out.print("Enter food number to remove (1-6): ");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= 6) {

            if (quantity[choice - 1] > 0) {

                quantity[choice - 1] = 0;

                System.out.println("Item removed successfully!");

            } else {
                System.out.println("Item not found in cart!");
            }

        } else {
            System.out.println("Invalid choice!");
        }
    }

    static void checkout() {

        if (calculateTotal() == 0) {
            System.out.println("Your cart is empty!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter delivery address: ");
        String address = sc.nextLine();

        System.out.println("\n========== FINAL BILL ==========");

        System.out.println("Customer: " + name);
        System.out.println("Address: " + address);

        for (int i = 0; i < 6; i++) {

            if (quantity[i] > 0) {

                System.out.println(
                    foods[i] + " x " + quantity[i] +
                    " = Rs." +
                    (prices[i] * quantity[i])
                );
            }
        }

        System.out.println("--------------------------------");
        System.out.println(
            "Grand Total: Rs." + calculateTotal()
        );

        System.out.println("--------------------------------");
        System.out.println("ORDER PLACED SUCCESSFULLY!");
        System.out.println("Thank you for choosing DashDrop!");
        System.out.println("Created by Redeemson");
        System.out.println("================================");

        for (int i = 0; i < 6; i++) {
            quantity[i] = 0;
        }
    }

    public static void main(String[] args) {

        System.out.println("WELCOME TO DASHDROP!");
        System.out.println("Created by Redeemson");

        int choice;

        do {

            showMenu();

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    // Add selected food
                    quantity[choice - 1]++;
                    System.out.println(
                        foods[choice - 1] +
                        " added to cart!"
                    );
                    break;

                case 7:
                    viewCart();
                    break;

                case 8:
                    removeItem();
                    break;

                case 9:
                    checkout();
                    break;

                case 0:
                    System.out.println("Thank you! Visit again.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
