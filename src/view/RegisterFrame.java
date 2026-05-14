package view;

import controller.RegisterController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirmPassword;
    private JButton btnSubmit;
    private JButton btnBack;
    private RegisterController registerController;

    public RegisterFrame() {
        this.registerController = new RegisterController();

        this.setTitle("Register - Simple Chess");
        this.setSize(400, 260);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout(10, 10));

        // 1. Title at the top
        JLabel lblTitle = new JLabel("CREATE NEW ACCOUNT", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.PLAIN, 18));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        this.add(lblTitle, BorderLayout.NORTH);

        // 2. Input area (3 rows, 2 columns)
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 15));
        panelInput.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));

        panelInput.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panelInput.add(txtUsername);

        panelInput.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panelInput.add(txtPassword);

        panelInput.add(new JLabel("Confirm Password:"));
        txtConfirmPassword = new JPasswordField();
        panelInput.add(txtConfirmPassword);

        this.add(panelInput, BorderLayout.CENTER);

        // 3. Buttons area at the bottom
        JPanel panelButtons = new JPanel(new FlowLayout());
        btnSubmit = new JButton("Register");
        btnBack = new JButton("Back to Login");
        panelButtons.add(btnSubmit);
        panelButtons.add(btnBack);
        this.add(panelButtons, BorderLayout.SOUTH);

        // Back Button
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });

        // Submit Button
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processRegistration();
            }
        });
    }

    private void processRegistration() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());
        String confirmPassword = new String(txtConfirmPassword.getPassword());

        if (username.trim().isEmpty() || password.trim().isEmpty() || confirmPassword.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
            txtConfirmPassword.setText("");
            txtConfirmPassword.requestFocus();
            return;
        }

        boolean success = registerController.register(username.trim(), password);
        if (success) {
            JOptionPane.showMessageDialog(this, "Account created successfully for: " + username + "\nPlease log in to play!", "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new LoginFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Unable to create account. Username may already exist or database is unavailable.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
