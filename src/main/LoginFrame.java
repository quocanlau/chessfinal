package main;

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
import model.User;
import model.UserDAO;

public class LoginFrame extends JFrame{
	private JTextField txtUsername;
	private JPasswordField txtPassword;
	private JButton btnLogin;
	private JButton btnRegister;
	
	public LoginFrame() {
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
				checkLogin();
				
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
	private void checkLogin() {
		String username = txtUsername.getText();
		String password = new String(txtPassword.getPassword());
		
		if(username.trim().isEmpty() || password.trim().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please enter your full username and password!", "Error", JOptionPane.WARNING_MESSAGE);
			return;
		}

		UserDAO userDAO = new UserDAO();
		User user = userDAO.login(username.trim(), password);
		if (user != null) {
			JOptionPane.showMessageDialog(this, "Hello " + username + ", login successful. Now let's play.");
			this.dispose();
			new GameFrame(user).setVisible(true);
		} else {
			JOptionPane.showMessageDialog(this, "Login failed. Please check your username and password.", "Login error", JOptionPane.ERROR_MESSAGE);
		}
	}
	

}
