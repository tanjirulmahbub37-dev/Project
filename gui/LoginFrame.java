import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;

    public LoginFrame() {
        setTitle("Food Card System - Portal");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185));
        JLabel titleLabel = new JLabel("WELCOME TO FOOD CAFE");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 20, 40));

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        userField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passField = new JPasswordField();

        formPanel.add(userLabel);
        formPanel.add(userField);
        formPanel.add(passLabel);
        formPanel.add(passField);
        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnRegister = new JButton("Register");
        JButton btnLogin = new JButton("Login");
        
        btnRegister.setBackground(new Color(39, 174, 96));
        btnRegister.setForeground(Color.WHITE);
        btnLogin.setBackground(new Color(41, 128, 185));
        btnLogin.setForeground(Color.WHITE);

        buttonPanel.add(btnRegister);
        buttonPanel.add(btnLogin);
        add(buttonPanel, BorderLayout.SOUTH);

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText().trim();
                String password = new String(passField.getPassword()).trim();

                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Fields cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (AppState.users.containsKey(username)) {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Username already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    AppState.users.put(username, password);
                    JOptionPane.showMessageDialog(LoginFrame.this, "Registration Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = userField.getText().trim();
                String password = new String(passField.getPassword()).trim();

                if (AppState.users.containsKey(username) && AppState.users.get(username).equals(password)) {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Login Successful!");
                    
                    AppState.loggedInUserCard = new FoodCard(username, 500);
                    
                    
                    new MainDashboardFrame().setVisible(true);
                    dispose(); 
                } else {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Invalid credentials!", "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}