import javax.swing.*;
import java.awt.*;

public class MainDashboardFrame extends JFrame {
    private JLabel lblBalance;
    private JTextArea txtReceipt;
    private JTextField txtFoodChoice;

    public MainDashboardFrame() {
        FoodCard card = AppState.loggedInUserCard;

        setTitle("Food Card System - Dashboard");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(44, 62, 80));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel lblWelcome = new JLabel("User Session: " + card.name);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 14));
        lblWelcome.setForeground(Color.WHITE);

        lblBalance = new JLabel("Current Balance: " + card.balance + " TK");
        lblBalance.setFont(new Font("Arial", Font.BOLD, 14));
        lblBalance.setForeground(new Color(46, 204, 113));

        topPanel.add(lblWelcome, BorderLayout.WEST);
        topPanel.add(lblBalance, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

       
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        leftPanel.setPreferredSize(new Dimension(320, 500));

        
        JPanel rechargePanel = new JPanel(new GridLayout(2, 2, 5, 5));
        rechargePanel.setBorder(BorderFactory.createTitledBorder("Account Refill Options"));
        JButton btnCash = new JButton("Recharge (Cash)");
        JButton btnBkash = new JButton("Recharge (bKash)");
        rechargePanel.add(btnCash);
        rechargePanel.add(btnBkash);
        leftPanel.add(rechargePanel);

        leftPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        JPanel orderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        orderPanel.setBorder(BorderFactory.createTitledBorder("Quick Checkout"));
        orderPanel.add(new JLabel("Enter Item # :"));
        txtFoodChoice = new JTextField(6);
        JButton btnOrder = new JButton("Buy Food");
        orderPanel.add(txtFoodChoice);
        orderPanel.add(btnOrder);
        leftPanel.add(orderPanel);

        leftPanel.add(Box.createRigidArea(new Dimension(0, 15)));

        txtReceipt = new JTextArea(10, 24);
        txtReceipt.setEditable(false);
        txtReceipt.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtReceipt.setText("--- TRANSACTION TERMINAL ---");
        JScrollPane receiptScroll = new JScrollPane(txtReceipt);
        leftPanel.add(new JLabel("Receipt Console Logs:"));
        leftPanel.add(receiptScroll);

        leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        JButton btnLogout = new JButton("Logout & Exit System");
        btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogout.setBackground(new Color(192, 57, 43));
        btnLogout.setForeground(Color.WHITE);
        leftPanel.add(btnLogout);

        add(leftPanel, BorderLayout.WEST);

        JTextArea menuDisplay = new JTextArea();
        menuDisplay.setEditable(false);
        menuDisplay.setFont(new Font("Monospaced", Font.PLAIN, 12));
        menuDisplay.setBackground(new Color(245, 245, 245));
        menuDisplay.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        menuDisplay.append("========================== DIGITAL FOOD MENU ==========================\n\n");
        menuDisplay.append(String.format(" %-23s | %-23s | %-23s\n", "1. Burger - 50 TK", "2. Pizza - 80 TK", "3. Sandwich - 40 TK"));
        menuDisplay.append(String.format(" %-23s | %-23s | %-23s\n", "4. Pasta - 70 TK", "5. Fries - 30 TK", "6. Hot Dog - 60 TK"));
        menuDisplay.append(String.format(" %-23s | %-23s | %-23s\n", "7. Chicken Roll - 55 TK", "8. Beef Roll - 65 TK", "9. Shawarma - 90 TK"));
        menuDisplay.append(String.format(" %-23s | %-23s | %-23s\n", "10. Noodles - 50 TK", "11. Fried Rice - 75 TK", "12. Chicken Wings - 85 TK"));
        menuDisplay.append(String.format(" %-23s | %-23s | %-23s\n", "13. Ice Cream - 35 TK", "14. Soft Drink - 20 TK", "15. Coffee - 25 TK"));
        menuDisplay.append(String.format(" %-23s | %-23s | %-23s\n", "16. Tea - 15 TK", "17. Cake - 45 TK", "18. Donut - 30 TK"));
        menuDisplay.append(String.format(" %-23s | %-23s \n\n", "19. Salad - 40 TK", "20. Juice - 35 TK"));

        menuDisplay.append("-------------------- COMBOS (10% Discount Auto-Applied) --------------------\n");
        menuDisplay.append(" 21. Burger + Fries + Drink - 90 TK\n");
        menuDisplay.append(" 22. Pizza + Soft Drink - 95 TK\n");
        menuDisplay.append(" 23. Pasta + Garlic Bread + Coffee - 120 TK\n");
        menuDisplay.append(" 24. Sandwich + Juice - 70 TK\n");
        menuDisplay.append(" 25. Fried Rice + Chicken Fry - 130 TK\n");
        menuDisplay.append(" 26. Noodles + Chicken Wings - 125 TK\n");
        menuDisplay.append(" 27. Shawarma + Soft Drink - 105 TK\n\n");
        menuDisplay.append(" * Note: Flat 15% System VAT applies to all final point purchases.");

        JScrollPane menuScroll = new JScrollPane(menuDisplay);
        menuScroll.setBorder(BorderFactory.createTitledBorder("Food Items Catalog"));
        add(menuScroll, BorderLayout.CENTER);
        btnCash.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter Cash Recharge Amount (TK):");
            if(input != null && !input.trim().isEmpty()) {
                try {
                    double amt = Double.parseDouble(input);
                    if(amt <= 0) throw new NumberFormatException();
                    card.recharge(amt);
                    updateUIState();
                    txtReceipt.setText("Recharged with Cash:\n+" + amt + " TK\nBalance updated.");
                } catch(NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please insert a valid currency configuration number.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnBkash.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Enter bKash Recharge Amount (TK):");
            if(input != null && !input.trim().isEmpty()) {
                try {
                    double amt = Double.parseDouble(input);
                    if(amt <= 0) throw new NumberFormatException();
                    card.payWithBkash(amt);
                    updateUIState();
                    txtReceipt.setText("Recharged with bKash Mobile Wallet:\n+" + amt + " TK\nBalance updated.");
                } catch(NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please insert a valid currency configuration number.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        
        btnOrder.addActionListener(e -> {
            try {
                int itemNum = Integer.parseInt(txtFoodChoice.getText().trim());
                String result = card.buyFood(itemNum);
                txtReceipt.setText(result);
                updateUIState();
            } catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid Item Number from the catalog menu.", "Selection Error", JOptionPane.WARNING_MESSAGE);
            }
        });
        btnLogout.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Logged out successfully. Thank you for visiting!");
            AppState.loggedInUserCard = null;
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    private void updateUIState() {
        lblBalance.setText("Current Balance: " + AppState.loggedInUserCard.balance + " TK");
        txtFoodChoice.setText("");
    }
}