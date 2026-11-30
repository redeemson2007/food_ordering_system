import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class FoodOrderingSystem extends JFrame {

    JTextField searchField, nameField, addressField;
    JPanel foodPanel;
    JTextArea cartArea;
    JLabel totalLabel, countLabel;

    ArrayList<String> cart = new ArrayList<>();
    ArrayList<Integer> prices = new ArrayList<>();

    int total = 0;

    String[] foods = {
        "Cheese Pizza", "Veg Burger",
        "Chicken Biryani", "Italian Pasta",
        "Sandwich", "French Fries"
    };

    int[] foodPrices = {
        199, 129, 249, 179, 99, 89
    };

    public FoodOrderingSystem() {

        setTitle("DashDrop - Food Ordering System");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Color.WHITE);

        // Header
        JPanel header = new JPanel(new FlowLayout());
        header.setBackground(new Color(35, 35, 35));

        JLabel title = new JLabel("DASHDROP");
        title.setForeground(Color.ORANGE);
        title.setFont(new Font("Arial", Font.BOLD, 28));

        searchField = new JTextField(18);

        JButton searchButton = new JButton("Search");
        JButton cartButton = new JButton("View Cart");

        countLabel = new JLabel("Cart: 0");
        countLabel.setForeground(Color.WHITE);

        header.add(title);
        header.add(searchField);
        header.add(searchButton);
        header.add(cartButton);
        header.add(countLabel);

        main.add(header, BorderLayout.NORTH);

        // Welcome Section
        JPanel welcome = new JPanel();
        welcome.setBackground(new Color(255, 125, 40));

        JLabel welcomeText = new JLabel(
            "Delicious Food Delivered Fast!"
        );

        welcomeText.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        welcome.add(welcomeText);

        // Food Menu
        foodPanel = new JPanel(
            new GridLayout(0, 3, 15, 15)
        );

        foodPanel.setBackground(Color.WHITE);
        foodPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        for (int i = 0; i < foods.length; i++) {
            addFoodCard(i);
        }

        JPanel center = new JPanel(new BorderLayout());
        center.add(welcome, BorderLayout.NORTH);
        center.add(new JScrollPane(foodPanel),
                   BorderLayout.CENTER);

        main.add(center, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel(
            "Created by Redeemson | Food Ordering System",
            JLabel.CENTER
        );

        footer.setOpaque(true);
        footer.setBackground(Color.DARK_GRAY);
        footer.setForeground(Color.WHITE);
        footer.setBorder(
            BorderFactory.createEmptyBorder(12, 5, 12, 5)
        );

        main.add(footer, BorderLayout.SOUTH);

        add(main);

        searchButton.addActionListener(e -> searchFood());

        cartButton.addActionListener(e -> showCart());

        setVisible(true);
    }

    // Food Cards
    void addFoodCard(int index) {

        JPanel card = new JPanel(new GridLayout(4, 1, 5, 5));

        card.setBackground(new Color(245, 245, 245));
        card.setBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY)
        );

        JLabel name = new JLabel(
            foods[index], JLabel.CENTER
        );

        name.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        JLabel price = new JLabel(
            "Price: Rs. " + foodPrices[index],
            JLabel.CENTER
        );

        JLabel emoji = new JLabel(
            new String[]{"🍕", "🍔", "🍛", "🍝", "🥪", "🍟"}[index],
            JLabel.CENTER
        );

        emoji.setFont(new Font("Arial", Font.PLAIN, 35));

        JButton addButton = new JButton("Add to Cart");

        addButton.setBackground(new Color(255, 125, 40));
        addButton.setForeground(Color.WHITE);

        addButton.addActionListener(e -> {
            cart.add(foods[index]);
            prices.add(foodPrices[index]);

            total += foodPrices[index];

            countLabel.setText("Cart: " + cart.size());

            JOptionPane.showMessageDialog(
                this, foods[index] + " Added Successfully!"
            );
        });

        card.add(emoji);
        card.add(name);
        card.add(price);
        card.add(addButton);

        foodPanel.add(card);
    }

    // Search Food
    void searchFood() {

        String search = searchField.getText().trim();

        foodPanel.removeAll();

        for (int i = 0; i < foods.length; i++) {

            if (foods[i].toLowerCase().contains(
                search.toLowerCase())) {

                addFoodCard(i);
            }
        }

        foodPanel.revalidate();
        foodPanel.repaint();
    }

    // Shopping Cart
    void showCart() {

        StringBuilder details = new StringBuilder();

        details.append("YOUR FOOD CART\n\n");

        for (int i = 0; i < cart.size(); i++) {

            details.append(cart.get(i))
                   .append(" - Rs. ")
                   .append(prices.get(i))
                   .append("\n");
        }

        details.append("\nTotal Amount: Rs. ")
               .append(total);

        String[] options = {"Remove Last Item", "Checkout", "Close"};

        int choice = JOptionPane.showOptionDialog(
            this,
            details.toString(),
            "Shopping Cart",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[2]
        );

        if (choice == 0) {

            if (!cart.isEmpty()) {

                int last = cart.size() - 1;

                total -= prices.get(last);

                cart.remove(last);
                prices.remove(last);

                countLabel.setText("Cart: " + cart.size());

                JOptionPane.showMessageDialog(
                    this, "Item Removed!"
                );
            }
        }

        else if (choice == 1) {
            checkout();
        }
    }

    // Checkout
    void checkout() {

        if (cart.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Your Cart is Empty!"
            );

            return;
        }

        nameField = new JTextField();
        addressField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(4, 1, 5, 5));

        panel.add(new JLabel("Customer Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Delivery Address:"));
        panel.add(addressField);

        int result = JOptionPane.showConfirmDialog(
            this,
            panel,
            "Customer Details",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            if (nameField.getText().trim().isEmpty()
                || addressField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please Enter All Details!"
                );

                return;
            }

            JOptionPane.showMessageDialog(
                this,
                "ORDER PLACED SUCCESSFULLY!\n\n" +
                "Customer: " + nameField.getText() +
                "\nTotal Amount: Rs. " + total +
                "\nThank You for Ordering!"
            );

            cart.clear();
            prices.clear();
            total = 0;

            countLabel.setText("Cart: 0");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new FoodOrderingSystem()
        );
    }
}
