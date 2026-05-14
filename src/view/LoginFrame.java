package view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import controller.LoginController;
import model.User;

public class LoginFrame extends JFrame{
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnRegister;
    private LoginController loginController;
    
    public LoginFrame() {
        this.loginController = new LoginController(this);
        
        this.setTitle("Đăng Nhập - Simple Chess");
        this.setSize(350,200);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new GridLayout(3, 1, 10, 10));
        
        JLabel lblTitle = new JLabel("Login Form", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.PLAIN, 18));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0)); 
        this.add(lblTitle);
        
        JPanel panelInput = new JPanel(new GridLayout(2, 2, 5, 5));
        panelInput.add(new JLabel("   Username: "));
        txtUsername = new JTextField();
        panelInput.add(txtUsername);
        
        panelInput.add(new JLabel("  Password: "));
        txtPassword = new JPasswordField();
        panelInput.add(txtPassword);
        
        JPanel panelButtons = new JPanel(new FlowLayout());
        btnLogin = new JButton("Log in");
        btnRegister = new JButton("Register");
        panelButtons.add(btnLogin);
        panelButtons.add(btnRegister);
        
        this.add(panelInput);
        this.add(panelButtons);
        
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loginController.handleLogin(txtUsername.getText(), new String(txtPassword.getPassword()));
            }
        });
        
        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); 
                new RegisterFrame().setVisible(true); 
            }
        });
    }
    
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
    
    public void closeAndOpenGame(User user) {
        this.dispose();
        new GameFrame(user).setVisible(true);
    }
}
