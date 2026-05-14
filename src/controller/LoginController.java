package controller;

import model.User;
import model.UserDAO;
import view.LoginFrame;

public class LoginController {
    private LoginFrame loginFrame;
    private UserDAO userDAO;

    public LoginController(LoginFrame loginFrame) {
        this.loginFrame = loginFrame;
        this.userDAO = new UserDAO();
    }

    public void handleLogin(String username, String password) {
        if (username.trim().isEmpty() || password.trim().isEmpty()) {
            loginFrame.showMessage("Please enter your username and password!");
            return;
        }

        User user = userDAO.login(username.trim(), password);
        if (user != null) {
            loginFrame.showMessage("Hello " + user.getUsername() + "! Login successful. Now let's play.");
            loginFrame.closeAndOpenGame(user);
        } else {
            loginFrame.showMessage("Invalid username or password. Please try again.");
        }
    }
}
